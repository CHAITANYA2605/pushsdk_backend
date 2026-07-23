# Push Notification Backend

A Spring Boot service for registering devices and delivering Firebase Cloud
Messaging notifications. Device and notification records are stored in
MongoDB.

## Stack

- Java 17 and Spring Boot
- Spring Web and Validation
- Spring Data MongoDB
- Firebase Admin SDK
- Spring Boot Actuator

## API overview

| Method | Path | Purpose |
| --- | --- | --- |
| `GET` | `/api/v1/health` | Service health |
| `POST` | device `/register` endpoint | Register or update a device |
| `POST` | notification `/send` endpoint | Send one notification |
| `POST` | notification `/sendtomulti` endpoint | Send to multiple devices |

See the controller annotations for the full class-level paths and DTO fields.

## Run locally

1. Start MongoDB.
2. Provide Firebase Admin credentials outside the repository.
3. Configure MongoDB and credential locations in the application config.
4. Start the service:

```bash
./mvnw spring-boot:run
```

Run tests with:

```bash
./mvnw test
```

## Security

Never commit a Firebase service-account private key. Use an environment
variable, workload identity, or an ignored local file, and rotate any
credential that has previously been published.

## Related repositories

- [Event engagement monorepo](https://github.com/CHAITANYA2605/eventandpush)
- [Android tracking SDK](https://github.com/CHAITANYA2605/androidsdkforTracking)
