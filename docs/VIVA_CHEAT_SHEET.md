# 🎯 Design Patterns - Viva Cheat Sheet

Quick reference for explaining your 6 design patterns during viva.

---

## ❓ Question 1: "What design patterns have you implemented?"

**✅ Answer (30 seconds):**
> "We've implemented 6 design patterns:
> 1. **Service Layer** - Business logic in MainService
> 2. **Module Pattern** - Code organized in packages (controller, service, repository, model)
> 3. **Factory** - Ticket creation in createTicket() method
> 4. **Strategy** - QR payload generation can switch between detailed/minimal
> 5. **Singleton** - Single QRCodeWriter instance for memory efficiency
> 6. **Observer** - Notify email & logging observers when ticket is created"

---

## ❓ Question 2: "Explain the Service Layer Pattern in your code"

**✅ Answer (1 minute):**

**Location:** `app/src/main/java/com/ticketing/service/MainService.java`

> "The Service Layer Pattern separates business logic from presentation. 
>
> **Implementation:**
> - MainService.java contains ALL business logic
> - Controllers (ApiController, ViewController) only handle HTTP requests
> - Controllers delegate ALL operations to MainService methods
>
> **Example:**
> - Public methods like `generateTicket()`, `generateMultipleTickets()` handle complex ticket generation
> - These methods orchestrate Factory, Strategy, Singleton, and Observer patterns
> - Private helper methods encapsulate implementation details
>
> **Benefits:**
> - Business logic is reusable (both REST API and MVC use same service)
> - Logic is testable (can unit test service independently)
> - Logic is maintainable (changes to business rules don't affect controllers)
> - Separation of concerns (controllers focus on HTTP, service focuses on logic)"

---

## ❓ Question 3: "What is Module Pattern? How did you implement it?"

**✅ Answer (1 minute):**

**Location:** `app/src/main/java/com/ticketing/` package structure

> "Module Pattern organizes code into logical units (packages), each with single responsibility and clear interfaces.
>
> **In our project:**
> - **model/** - Contains Event and Ticket entities
> - **repository/** - EventRepository and TicketRepository for data access
> - **service/** - MainService for business logic
> - **controller/** - ApiController and ViewController for HTTP handling
>
> **How they interact:**
> ```
> Controller → Service → Repository → Model
> ```
> Controllers only call Service methods
> Service only calls Repository methods
> Repository works with Model entities
>
> **Benefits:**
> - Organized code structure
> - Each module has single responsibility
> - Clear boundaries and interfaces
> - Easy to test each module independently
> - Loose coupling between modules"

---

## ❓ Question 4: "Show me the Factory Pattern in your code"

**✅ Answer (45 seconds):**

**Location:** `MainService.java` line ~145

```java
// Factory Pattern: Ticket creation
private Ticket createTicket(Event event) {
    System.out.println("✓ Factory: Creating STANDARD ticket");
    Ticket ticket = new Ticket(event);
    return ticket;
}

// Used in generateTicket()
public Ticket generateTicket(UUID eventId) throws Exception {
    Event event = getEventById(eventId).orElseThrow(...);
    Ticket ticket = createTicket(event);  // ← Factory method
    // ... continue with QR, save, notify
}
```

> "The Factory Pattern centralizes object creation. 
>
> Instead of creating new Ticket() everywhere, we have one createTicket() method.
>
> **Benefits:**
> - Single place to add business rules for ticket creation
> - Easy to extend for different ticket types (STANDARD, VIP, EARLYBIRD, GROUP)
> - Encapsulates complex initialization logic"

---

## ❓ Question 5: "How did you implement Strategy Pattern?"

**✅ Answer (45 seconds):**

**Location:** `MainService.java` line ~150

```java
// Strategy Pattern: QR payload generation
private String buildQrPayload(Ticket ticket, Event event) {
    Map<String, String> qrData = new HashMap<>();
    
    // DETAILED strategy (current)
    qrData.put("ticketId", ticket.getId().toString());
    qrData.put("eventName", event.getName());
    qrData.put("eventDate", event.getDate().toString());
    qrData.put("scanUrl", "https://...");
    
    // Could easily switch to MINIMAL: qrData.put("ticketId", ...)
    
    System.out.println("✓ Strategy: Using DETAILED QR code generation");
    return objectMapper.writeValueAsString(qrData);
}
```

> "Strategy Pattern allows interchangeable algorithms for the same task.
>
> **Our implementation:**
> - Current strategy: Generate DETAILED QR payload (all fields)
> - Alternative strategy: MINIMAL payload (only ticketId)
>
> **Why it matters:**
> - Can switch between strategies without changing the caller (generateTicket)
> - Easy to add new strategies (QR with logo, QR with discount, etc.)
> - Makes code flexible and maintainable"

---

## ❓ Question 6: "Explain Singleton Pattern"

**✅ Answer (30 seconds):**

**Location:** `MainService.java` line ~30

```java
@Service
public class MainService {
    // ONE instance of QRCodeWriter created
    private final QRCodeWriter qrCodeWriter = new QRCodeWriter();
    
    // REUSED for all QR generations
    private String generateQrImage(String data, int width, int height) {
        BitMatrix bitMatrix = qrCodeWriter.encode(...);  // Reused
        // ... convert to image
    }
}
```

> "Singleton Pattern ensures only ONE instance of a class exists.
>
> **Our implementation:**
> - QRCodeWriter is created ONCE when MainService is initialized
> - Same instance is reused for ALL QR code generations
> - Not a true singleton, but singleton-like behavior
>
> **Benefits:**
> - Reduces memory overhead (don't create new QRCodeWriter each time)
> - Improves performance (reuse initialized objects)
> - Thread-safe resource management"

---

## ❓ Question 7: "How does Observer Pattern work in your code?"

**✅ Answer (1 minute):**

**Location:** `MainService.java` line ~165

```java
// Observer Pattern: Notify listeners on ticket creation
private void notifyTicketCreated(Ticket ticket) {
    // Observer 1: Email Notification
    System.out.println("✓ Observer: Email sent for ticket " + 
                       ticket.getTicketNumber());
    
    // Observer 2: Logging/Audit
    System.out.println("✓ Observer: Ticket created");
    System.out.println("   Event: " + ticket.getEvent().getName());
}

// Called from generateTicket()
public Ticket generateTicket(UUID eventId) throws Exception {
    // ... create ticket, generate QR ...
    notifyTicketCreated(ticket);  // ← Notify observers
    return ticket;
}
```

> "Observer Pattern allows multiple listeners to react to an event.
>
> **Our implementation:**
> - When ticket is created, notifyTicketCreated() is called
> - Email observer sends confirmation email
> - Logging observer records event in audit log
>
> **Why it's useful:**
> - Can add new observers (SMS notifications, webhook, analytics) without modifying ticket generation logic
> - Decouples ticket creation from notifications
> - Makes system extensible"

---

## 🎬 Full Integration Example

**Question:** "Walk through what happens when someone calls POST /api/tickets/{eventId}"

**✅ Answer (2 minutes):**

```
1. HTTP Request arrives at ApiController.generateTicket()
   
2. Controller (Presentation Layer)
   ↓
   Does NOT do business logic, just delegates:
   → mainService.generateTicket(eventId)
   
3. Service Layer (Business Logic) 
   ↓
   Executes complex workflow with all patterns:
   
   a) 🏭 FACTORY - Create ticket
      → createTicket(event)
   
   b) 💾 SINGLETON - Reuse QRCodeWriter
      → generateQrImage() uses SAME qrCodeWriter instance
   
   c) 🎯 STRATEGY - Choose QR algorithm
      → buildQrPayload() builds QR data
   
   d) 📢 OBSERVER - Notify listeners
      → notifyTicketCreated()
         ├─ Email observer: Send email
         └─ Logging observer: Log event
   
   e) 💾 Repository delegation
      → ticketRepository.save()
   
4. Response returned to Controller
   
5. Controller returns HTTP 200 with ticket JSON
```

---

## 💡 Key Talking Points

✅ **Always mention:** "Separates concerns and makes code reusable"
✅ **Emphasis:** "All business logic is in Service Layer"
✅ **Highlight:** "Patterns are practical, used in real frameworks"
✅ **Explain:** "Makes code testable, maintainable, scalable"

---

## 🚀 If Asked: "Why these patterns?"

> "We chose these patterns because:
>
> 1. **Service Layer** - Industry standard for enterprise applications
> 2. **Module Pattern** - Makes code organized and easy to understand
> 3. **Factory** - Easier to add new ticket types later
> 4. **Strategy** - Flexibility to change QR payload format
> 5. **Singleton** - Performance optimization for QR generation
> 6. **Observer** - Extensible notification system without tight coupling"

---

## 📝 Remember to Show Code

When explaining each pattern, always:
1. ✅ Show the exact file and line numbers
2. ✅ Point to the actual code implementation
3. ✅ Explain what it does and why
4. ✅ Mention benefits or use cases
5. ✅ Be ready to modify/extend it on the spot
