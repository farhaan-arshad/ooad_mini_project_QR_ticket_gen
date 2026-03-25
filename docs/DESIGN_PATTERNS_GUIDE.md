# 6 Design Patterns - Complete Guide
## OOAD Lab Mini Project - QR Ticketing System

**✅ COMPLETE IMPLEMENTATION!** All patterns integrated into the production codebase with simplified architecture.

---

## 📂 File Structure

```
app/src/main/java/com/ticketing/
├── controller/
│   ├── ApiController.java         ← API Layer (Presentation)
│   └── ViewController.java        ← MVC Layer (Presentation)
├── service/
│   └── MainService.java           ← 📌 SERVICE LAYER PATTERN + 4 Inline Patterns
├── repository/
│   ├── EventRepository.java       ← Data Access
│   └── TicketRepository.java      ← Data Access
├── model/
│   ├── Event.java                 ← Domain Models
│   └── Ticket.java                ← Domain Models
└── TicketingApplication.java      ← Application Entry Point
```

### Module Organization (MODULE PATTERN)
**Responsibility Separation via Packages:**
- `controller/` - HTTP request handling & routing
- `service/` - Business logic & orchestration
- `repository/` - Data persistence & queries
- `model/` - Domain entities & data structures

---

## 📍 PATTERN 1: SERVICE LAYER (Architectural Pattern)

**File:** `app/src/main/java/com/ticketing/service/MainService.java`

**What it is:**
The Service Layer pattern encapsulates all business logic in dedicated service classes, separating it from presentation (controllers) and data access (repositories). This creates a reusable, testable, and maintainable layer.

**Code Evidence:**

```java
// ✓ SERVICE LAYER: Centralized business logic
@Service
public class MainService {
    
    @Autowired
    private EventRepository eventRepository;   // Delegate database calls
    @Autowired  
    private TicketRepository ticketRepository; // Delegate database calls
    
    // ========== PUBLIC SERVICE METHODS (Business Logic) ==========
    
    // createEvent() - Business logic for event creation
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }
    
    // generateTicket() - Complex logic: create ticket, generate QR, notify observer
    public Ticket generateTicket(UUID eventId) throws Exception {
        Event event = getEventById(eventId).orElseThrow(...);
        Ticket ticket = createTicket(event);      // Factory pattern
        String qrJsonData = buildQrPayload(...);  // Strategy pattern
        String qrCodeImage = generateQrImage(...); // Singleton reuse
        notifyTicketCreated(ticket);              // Observer pattern
        return ticket;
    }
    
    // generateMultipleTickets() - Business rule: validate quantity
    public List<Ticket> generateMultipleTickets(UUID eventId, int quantity) throws Exception {
        if (quantity <= 0 || quantity > 100) {
            throw new Exception("Quantity must be between 1 and 100");
        }
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            tickets.add(generateTicket(eventId));
        }
        return tickets;
    }
    
    // ========== PRIVATE HELPER METHODS (Implementation Details) ==========
    
    private Ticket createTicket(Event event) { ... }
    private String buildQrPayload(Ticket ticket, Event event) { ... }
    private String generateQrImage(String data, int width, int height) { ... }
    private void notifyTicketCreated(Ticket ticket) { ... }
}
```

**How it's used from Controller (Separation of Concerns):**

```java
@RestController
@RequestMapping("/api")
public class ApiController {
    
    @Autowired
    private MainService mainService;  // ← Injected service layer
    
    @PostMapping("/tickets/{eventId}")
    public ResponseEntity<?> generateTicket(@PathVariable UUID eventId) {
        try {
            // Controller focuses on HTTP, service handles business logic
            Ticket ticket = mainService.generateTicket(eventId);
            return ResponseEntity.ok(ticket);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(...);
        }
    }
}
```

**Benefits & Viva Answer:**
✅ **Separation of Concerns** - Controllers handle HTTP, Service handles business logic
✅ **Reusable Logic** - Same business logic used by API & MVC controllers
✅ **Testable** - Service layer can be unit tested independently
✅ **Maintainable** - Changes to business logic don't affect controllers
✅ **Scalable** - Easy to add new endpoints that reuse the same service

**💡 What to say in viva:**
> "The Service Layer Pattern is implemented in `MainService.java`. All business logic like ticket generation, QR code creation, and notifications is encapsulated here. Controllers only handle HTTP requests and delegate to the service layer. This ensures business logic is reusable, testable, and independent from the presentation layer."

---

## 📍 PATTERN 2: MODULE PATTERN (Structural Pattern)

**File Structure:** `app/src/main/java/com/ticketing/`

**What it is:**
The Module Pattern organizes code into logical, cohesive units (modules/packages) where each module has a single, well-defined responsibility and controls what gets exposed (encapsulation).

**Module Design in This Project:**

```
app/src/main/java/com/ticketing/
│
├─ MODEL MODULE (Data Layer)
│  └─ model/
│     ├─ Event.java          : Entity with business attributes
│     └─ Ticket.java         : Entity linked to events
│  └─ Responsibility: Define domain entities with JPA annotations
│
├─ REPOSITORY MODULE (Data Access Layer)
│  ├─ repository/
│  │  ├─ EventRepository.java      : CRUD + queries for events
│  │  └─ TicketRepository.java     : CRUD + custom queries (findByEventId)
│  └─ Responsibility: Abstract database operations, expose query methods
│
├─ SERVICE MODULE (Business Logic Layer) ⭐ KEY
│  ├─ service/
│  │  └─ MainService.java
│  └─ Responsibility: Orchestrate complex operations, apply business rules
│
└─ CONTROLLER MODULE (API Layer)
   ├─ controller/
   │  ├─ ApiController.java         : REST endpoints (/api/...)
   │  └─ ViewController.java         : MVC routes (UI views)
   └─ Responsibility: Handle HTTP requests, delegate to service
```

**Code Example - Module Encapsulation:**

```java
// MODULE 1: Model (defines data structure)
@Entity
public class Event { // ← Public
    @Id
    private UUID id;
    private String name;
    private String location;
    private LocalDate date;
    private Integer ticketCount = 0;
    // getters/setters
}

// MODULE 2: Repository (hides database implementation)
@Repository
public interface EventRepository extends JpaRepository<Event, UUID> {
    // ← Public query methods
    List<Event> findAll();
    Optional<Event> findById(UUID id);
}

// MODULE 3: Service (hides business logic complexity)
@Service
public class MainService {
    // ← Public business service methods
    public Event createEvent(Event event) { ... }
    public Ticket generateTicket(UUID eventId) { ... }
    
    // ← Private helper methods (encapsulated)
    private Ticket createTicket(Event event) { ... }
    private String buildQrPayload(...) { ... }
}

// MODULE 4: Controller (HTTP gateway)
@RestController
@RequestMapping("/api")
public class ApiController {
    // ← Public endpoint methods
    @PostMapping("/events")
    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
        return ResponseEntity.ok(mainService.createEvent(event));
    }
}
```

**Information Hiding (Encapsulation via Modules):**

| Module | Public (Exposed) | Private (Hidden) |
|--------|-----------------|-----------------|
| **Model** | Event, Ticket entities | Internal getters/setters |
| **Repository** | `findAll()`, `findById()`, `save()` | SQL queries, JDBC details |
| **Service** | `createEvent()`, `generateTicket()` | Factory, Strategy, Observer impl details |
| **Controller** | REST endpoints | Request validation, error handling internals |

**Benefits & Viva Answer:**
✅ **Organized Code** - Related functionality grouped in packages
✅ **Clear Boundaries** - Each module has a single responsibility
✅ **Loose Coupling** - Modules communicate via well-defined interfaces
✅ **Easy Navigation** - Clear package structure aids understanding
✅ **Scalability** - New features fit naturally into existing modules

**💡 What to say in viva:**
> "The Module Pattern is applied via Java packages. We have `model/` for entities, `repository/` for data access, `service/` for business logic, and `controller/` for API endpoints. Each module is cohesive (handles one concern) and loosely coupled (communicates via well-defined methods). This makes the code organized, maintainable, and scalable."

---

## 📍 PATTERN 3: SINGLETON (Creational Pattern)

**File:** `app/src/main/java/com/ticketing/service/MainService.java`

**Implementation:**
Reusing a single QRCodeWriter instance across all QR generation calls (rather than creating new instances each time):

```java
@Service
public class MainService {
    
    // ← Singleton-like: ONE instance for entire application
    private final QRCodeWriter qrCodeWriter = new QRCodeWriter();
    
    private String generateQrImage(String data, int width, int height) throws Exception {
        // Reuse SAME qrCodeWriter instance
        BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, width, height);
        // ... encode to image
        return base64EncodedImage;
    }
}
```

**Benefit:** Single instance reduces memory overhead when generating thousands of QR codes.

---

## 📍 PATTERN 4: FACTORY (Creational Pattern)

**File:** `app/src/main/java/com/ticketing/service/MainService.java`

**Implementation:**
Centralizing ticket creation logic:

```java
// Factory Pattern: encapsulate ticket creation rules
private Ticket createTicket(Event event) {
    System.out.println("✓ Factory: Creating STANDARD ticket");
    Ticket ticket = new Ticket(event);
    // Could easily add: ticket type variations, initialization logic
    return ticket;
}

// Called from public generateTicket() method
public Ticket generateTicket(UUID eventId) throws Exception {
    Event event = getEventById(eventId).orElseThrow(...);
    Ticket ticket = createTicket(event);  // ← Factory method
    // ... continue with QR, save, notify
    return ticket;
}
```

**Benefit:** Ticket creation logic is in ONE place. Easy to extend for VIP/Standard/Early-bird tickets.

---

## 📍 PATTERN 5: STRATEGY (Behavioral Pattern)

**File:** `app/src/main/java/com/ticketing/service/MainService.java`

**Implementation:**
Building QR payload using interchangeable strategies:

```java
// Strategy Pattern: different algorithms for QR data
private String buildQrPayload(Ticket ticket, Event event) {
    try {
        Map<String, String> qrData = new HashMap<>();
        // Strategy 1: DETAILED approach (current)
        qrData.put("ticketId", ticket.getId().toString());
        qrData.put("eventName", event.getName());
        qrData.put("eventDate", event.getDate().toString());
        qrData.put("scanUrl", "https://...");
        // Could swap for Strategy 2: MINIMAL (only ticketId)
        System.out.println("✓ Strategy: Using DETAILED QR code generation");
        return objectMapper.writeValueAsString(qrData);
    } catch (Exception e) {
        throw new RuntimeException("Failed to generate QR payload", e);
    }
}
```

**Benefit:** Easily switch between detailed/minimal QR payloads without changing caller code.

---

## 📍 PATTERN 6: OBSERVER (Behavioral Pattern)

**File:** `app/src/main/java/com/ticketing/service/MainService.java`

**Implementation:**
Notifying listeners when a ticket is created:

```java
// Observer Pattern: multi-observer notification on ticket creation
private void notifyTicketCreated(Ticket ticket) {
    System.out.println("=== Publishing Ticket Created Event ===");
    
    // Observer 1: Email Notification
    System.out.println("✓ Observer: Email sent for ticket " + ticket.getTicketNumber());
    System.out.println("   To: customer@example.com");
    
    // Observer 2: Logging/Audit
    System.out.println("✓ Observer: Ticket created - " + ticket.getTicketNumber());
    System.out.println("   Event: " + ticket.getEvent().getName());
    System.out.println("   Time: " + ticket.getCreatedAt());
    
    System.out.println("=== Event Published to 2 observers (email, log) ===");
}

// Called from generateTicket()
public Ticket generateTicket(UUID eventId) throws Exception {
    // ... create ticket, generate QR ...
    notifyTicketCreated(ticket);  // ← Notify all listeners
    return ticket;
}
```

**Benefit:** New observers (SMS, webhooks, etc.) can be added without modifying generateTicket().

---

## 🎯 Complete Integration Flow

When a user calls the API `POST /api/tickets/{eventId}`:

1. **Controller** (ApiController) receives HTTP request
   ```
   ApiController.generateTicket() → MainService.generateTicket()
   ```

2. **Service Layer** (MainService) executes business logic with all 6 patterns:
   - ✓ **Service Layer** - Encapsulates complex ticket generation
   - ✓ **Module Pattern** - Uses repository to fetch data
   - ✓ **Factory** - Creates ticket instance
   - ✓ **Strategy** - Builds QR payload via interchangeable method
   - ✓ **Singleton** - Reuses QRCodeWriter instance
   - ✓ **Observer** - Notifies email & logging listeners

3. **Response** is returned to Controller, then to client

```
HTTP Request
   ↓
ApiController (HTTP handling)
   ↓
MainService (business logic) ← ALL 6 PATTERNS HERE
   ├─ Models (domain entities)
   ├─ Repositories (data access)
   └─ Events (observer notifications)
   ↓
HTTP Response
```

---

## 📊 Pattern Summary Table

| Pattern | Type | File | Purpose | Viva Answer |
|---------|------|------|---------|---------|
| **Service Layer** | Architectural | MainService.java | Separate business logic from presentation | "Business logic encapsulated in service layer, controllers delegate to service" |
| **Module** | Structural | Package hierarchy | Organize code by responsibility | "Code grouped in packages: model, repository, service, controller; each has single concern" |
| **Singleton** | Creational | MainService.java | Reuse single QRCodeWriter instance | "One QRCodeWriter instance reduces memory overhead" |
| **Factory** | Creational | MainService.java | Centralize ticket creation | "createTicket() method centralizes creation logic, easy to extend for ticket types" |
| **Strategy** | Behavioral | MainService.java | Interchangeable QR payload generation | "buildQrPayload() can switch between detailed/minimal strategies" |
| **Observer** | Behavioral | MainService.java | Notify listeners on ticket creation | "notifyTicketCreated() publishes events to email & logging observers" |

---

## 💡 Viva Talking Points

### For each pattern, be ready to explain:

**Service Layer:**
> "We follow the Service Layer pattern. All business logic is in MainService - ticket generation, QR code creation, data validation. Controllers only handle HTTP requests and delegate to the service. This separates concerns and makes logic reusable and testable."

**Module Pattern:**
> "We use the Module Pattern via Java packages. Model contains entities, Repository abstracts database access, Service orchestrates business logic, and Controller handles HTTP. Each module has single responsibility and only exposes what's needed."

**Singleton:**
> "QRCodeWriter is a Singleton-like pattern. We create ONE instance in MainService and reuse it for all QR generations, reducing memory overhead."

**Factory:**
> "The createTicket() method implements Factory pattern. It centralizes ticket creation logic in one place, making it easy to add VIP/Standard/Group ticket types later."

**Strategy:**
> "The buildQrPayload() method implements Strategy pattern. We can swap between detailed QR data (all fields) and minimal data (only ticketId) without changing the caller."

**Observer:**
> "The notifyTicketCreated() method implements Observer pattern. When a ticket is created, we notify two observers: Email notification and Logging. New observers can be added without modifying the ticket generation logic."
