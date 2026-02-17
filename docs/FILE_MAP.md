# File Map

## Root
- [docs/README.md](../docs/README.md): Project overview and setup instructions.

## App (Spring Boot)
- [app/pom.xml](../app/pom.xml): Maven build, Spring Boot 3.2.x, H2, JPA, Thymeleaf, ZXing.
- [app/src/main/java/com/ticketing/TicketingApplication.java](../app/src/main/java/com/ticketing/TicketingApplication.java): Application entrypoint and global CORS config.
- [app/src/main/java/com/ticketing/controller/ApiController.java](../app/src/main/java/com/ticketing/controller/ApiController.java): REST endpoints under `/api` for events and tickets.
- [app/src/main/java/com/ticketing/controller/ViewController.java](../app/src/main/java/com/ticketing/controller/ViewController.java): MVC routes serving Thymeleaf pages (home, create, tickets, manage).
- [app/src/main/java/com/ticketing/service/MainService.java](../app/src/main/java/com/ticketing/service/MainService.java): Central business logic; inline factory/strategy/singleton/observer patterns; generates tickets and QR payloads.
- [app/src/main/java/com/ticketing/model/Event.java](../app/src/main/java/com/ticketing/model/Event.java): JPA entity for events with ticket prefix and counter.
- [app/src/main/java/com/ticketing/model/Ticket.java](../app/src/main/java/com/ticketing/model/Ticket.java): JPA entity for tickets linked to events; stores QR image data and ticket number.
- [app/src/main/java/com/ticketing/repository/EventRepository.java](../app/src/main/java/com/ticketing/repository/EventRepository.java): Spring Data JPA repository for events.
- [app/src/main/java/com/ticketing/repository/TicketRepository.java](../app/src/main/java/com/ticketing/repository/TicketRepository.java): Spring Data JPA repository for tickets with `findByEventId`.

## App resources
- [app/src/main/resources/application.properties](../app/src/main/resources/application.properties): Server, H2 in-memory DB, JPA tuning, and CORS settings.
- [app/src/main/resources/templates/home.html](../app/src/main/resources/templates/home.html): Landing page listing events with quick links.
- [app/src/main/resources/templates/event-form.html](../app/src/main/resources/templates/event-form.html): Form to create events.
- [app/src/main/resources/templates/tickets.html](../app/src/main/resources/templates/tickets.html): UI to generate single/bulk tickets and show QR codes.
- [app/src/main/resources/templates/manage.html](../app/src/main/resources/templates/manage.html): Management view for deleting events or tickets.
- [app/src/main/resources/static/css/app.css](../app/src/main/resources/static/css/app.css): Dark minimalist styling shared across pages.

## Notes
- Empty pattern/config folders were removed after inlining design patterns in `MainService`.
- H2 in-memory database is used by default.
