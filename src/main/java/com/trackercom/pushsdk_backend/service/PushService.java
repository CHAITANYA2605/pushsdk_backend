package com.trackercom.pushsdk_backend.service;

import com.google.firebase.messaging.*;
import com.trackercom.pushsdk_backend.model.Device;
import com.trackercom.pushsdk_backend.model.PushNotification;
import com.trackercom.pushsdk_backend.repository.DeviceRepository;
import com.trackercom.pushsdk_backend.repository.PushNotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import com.google.firebase.messaging.*;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PushService {

    private final DeviceRepository deviceRepository;
    private final PushNotificationRepository notificationRepository;

    @Async
    public void send(String userId, String title, String body, Map<String, String> data) {
        if (userId == null || userId.isBlank()) {
            try {
                Message message = Message.builder()
                        .setTopic("all")
                        .setNotification(
                                Notification.builder()
                                        .setTitle(title)
                                        .setBody(body)
                                        .build()
                        )
                        .putAllData(data)
                        .build();

        var est=FirebaseMessaging.getInstance().send(message);
                log.info("Broadcast push sent to topic: all++++"+est);

            } catch (Exception e) {
                log.error("Broadcast push failed", e);
            }

            notificationRepository.save(
                    PushNotification.builder()
                            .userId(null)
                            .title(title)
                            .body(body)
                            .data(data)
                            .sentAt(System.currentTimeMillis())
                            .build()
            );
            return;
        }

        // =========================
        // SEND TO SINGLE USER
        // =========================
        Device devices = deviceRepository.findByUserId(userId);

            try {
                Message message = Message.builder()
                        .setToken(devices.getFcmToken())
                        .setNotification(
                                Notification.builder()
                                        .setTitle(title)
                                        .setBody(body)
                                        .build()
                        )
                        .putAllData(data)
                        .build();

                FirebaseMessaging.getInstance().send(message);
                log.info("Push sent to {}", devices.getFcmToken());

            } catch (Exception e) {
                log.error("Push failed for {}", devices.getFcmToken(), e);
            }


        notificationRepository.save(
                PushNotification.builder()
                        .userId(userId)
                        .title(title)
                        .body(body)
                        .data(data)
                        .sentAt(System.currentTimeMillis())
                        .build()
        );
    }
}