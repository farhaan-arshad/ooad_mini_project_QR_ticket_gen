# QR Ticketing System

All-in-Java QR ticketing app. Spring Boot serves the API and the Thymeleaf UI from the same JAR (no Python/static server needed).

## Prereqs
- Java 17+
- Maven

## Run the app (one process on :8080)
```bash
cd app
mvn clean package -DskipTests
java -jar target/qr-ticketing-system-1.0.0.jar
```
Then open http://localhost:8080. Pages:
- Home (event list)
- Create Event (/events/new)
- Generate Tickets (/tickets)
- Manage (/manage)

## If port 8080 is busy
```bash
lsof -ti tcp:8080 | xargs kill -9 2>/dev/null || echo "8080 already free"
```

## API (still available)
```bash
# list events
curl http://localhost:8080/api/events

# create event
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{"name":"Sample","date":"2026-02-25","location":"Hall A","description":"Demo","ticketPrefix":"SAM"}'

# generate a ticket
curl -X POST http://localhost:8080/api/tickets/{EVENT_ID}
```

## Notes
- H2 is in-memory; data resets on restart.
- Design patterns (Singleton, Factory, Strategy, Observer) are implemented inline in app/src/main/java/com/ticketing/service/MainService.java.
- The legacy /frontend folder is no longer used; UI is served by Spring Boot.
