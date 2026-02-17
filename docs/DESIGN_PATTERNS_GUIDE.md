# 4 Design Patterns - SIMPLIFIED Structure
## OOAD Lab Mini Project - QR Ticketing System

**✅ SIMPLIFIED!** All patterns combined into just **4 files** for easy screenshots.

---

## 📂 NEW Simple File Structure

```
app/src/main/java/com/ticketing/patterns/
├── SingletonPattern.java         ← Pattern 1
├── TicketFactoryPattern.java     ← Pattern 2  
├── QRCodeStrategyPattern.java    ← Pattern 3
└── ObserverPattern.java          ← Pattern 4
```

**Integration:** `app/src/main/java/com/ticketing/service/TicketService.java`

---

## 📍 PATTERN 1: SINGLETON

**File:** `app/src/main/java/com/ticketing/patterns/SingletonPattern.java`

**Everything in ONE file** - screenshot the whole class!

```java
public class SingletonPattern {
    
    public static class QRCodeGenerator {
        // SINGLETON: Single instance
        private static final QRCodeGenerator INSTANCE = new QRCodeGenerator();
        
        // Private constructor
        private QRCodeGenerator() {
            this.qrCodeWriter = new QRCodeWriter();
        }
        
        // Get instance method
        public static QRCodeGenerator getInstance() {
            return INSTANCE;
        }
        
        public String generateQRCode(String data, int width, int height) {
            // ... QR generation code
        }
    }
}
```

---

## 📍 PATTERN 2: FACTORY

**File:** `app/src/main/java/com/ticketing/patterns/TicketFactoryPattern.java`

**Everything in ONE file** - enum + factory method together!

```java
@Component
public class TicketFactoryPattern {
    
    // Enum for ticket types (all in same file)
    public enum TicketType {
        STANDARD, VIP, EARLYBIRD, GROUP
    }
    
    // Factory method
    public Ticket createTicket(TicketType type, Event event) {
        Ticket ticket = new Ticket(event);
        switch (type) {
            case STANDARD:
                System.out.println("✓ Factory: Creating STANDARD ticket");
                break;
            case VIP:
                System.out.println("✓ Factory: Creating VIP ticket");
                break;
            // ... other cases
        }
        return ticket;
    }
}
```

---

## 📍 PATTERN 3: STRATEGY

**File:** `app/src/main/java/com/ticketing/patterns/QRCodeStrategyPattern.java`

**Everything in ONE file** - interface + both strategies as inner classes!

```java
public class QRCodeStrategyPattern {
    
    // Strategy Interface
    public interface QRCodeStrategy {
        String generateQRData(Ticket ticket, Event event);
    }
    
    // Strategy 1: Basic (inner class)
    @Component
    public static class BasicQRCodeStrategy implements QRCodeStrategy {
        @Override
        public String generateQRData(Ticket ticket, Event event) {
            // Minimal QR data
        }
    }
    
    // Strategy 2: Detailed (inner class)
    @Component
    public static class DetailedQRCodeStrategy implements QRCodeStrategy {
        @Override
        public String generateQRData(Ticket ticket, Event event) {
            // Comprehensive QR data
        }
    }
}
```

---

## 📍 PATTERN 4: OBSERVER

**File:** `app/src/main/java/com/ticketing/patterns/ObserverPattern.java`

**Everything in ONE file** - interface + publisher + all observers!

```java
public class ObserverPattern {
    
    // Observer Interface
    public interface TicketEventListener {
        void onTicketCreated(Ticket ticket);
    }
    
    // Observer 1 (inner class)
    @Component
    public static class EmailNotificationListener implements TicketEventListener {
        @Override
        public void onTicketCreated(Ticket ticket) {
            System.out.println("✓ Observer: Email sent");
        }
    }
    
    // Observer 2 (inner class)
    @Component
    public static class LoggingListener implements TicketEventListener {
        @Override
        public void onTicketCreated(Ticket ticket) {
            System.out.println("✓ Observer: Logged");
        }
    }
    
    // Publisher (inner class)
    @Component
    public static class TicketEventPublisher {
        public void publishTicketCreated(Ticket ticket) {
            // Notify all observers
        }
    }
}
```

---

## 🎯 Integration in TicketService

**File:** `app/src/main/java/com/ticketing/service/TicketService.java`

Screenshot the **generateTicket()** method showing all 4 patterns:

```java
public Ticket generateTicket(UUID eventId) throws Exception {
    Event event = eventService.getEventById(eventId)
            .orElseThrow(() -> new Exception("Event not found"));

    // PATTERN 1: FACTORY
    Ticket ticket = ticketFactory.createTicket(
        TicketFactoryPattern.TicketType.STANDARD, event);
    
    // PATTERN 2: STRATEGY
    String qrJsonData = qrCodeStrategy.generateQRData(ticket, event);
    
    // PATTERN 3: SINGLETON
    SingletonPattern.QRCodeGenerator qrGenerator = 
        SingletonPattern.QRCodeGenerator.getInstance();
    String qrCodeImage = qrGenerator.generateQRCode(qrJsonData, 300, 300);
    
    // PATTERN 4: OBSERVER
    ticketEventPublisher.publishTicketCreated(ticket);
    
    return ticket;
}
```

---

## 📸 Screenshot Checklist (Just 5 Files!)

### ✅ For Screenshots:
1. **SingletonPattern.java** - Complete file
2. **TicketFactoryPattern.java** - Complete file  
3. **QRCodeStrategyPattern.java** - Complete file (shows all 3 strategies)
4. **ObserverPattern.java** - Complete file (shows all 4 classes)
5. **TicketService.java** - The `generateTicket()` method (lines showing all 4 patterns)

### ✅ Console Output:
When you generate a ticket, you'll see:
```
========== DESIGN PATTERNS IN ACTION ==========
✓ Factory: Creating STANDARD ticket
✓ Strategy: Using DETAILED QR code generation  
✓ QRCodeGenerator Singleton instance created

=== Publishing Ticket Created Event ===
✓ Observer: Email sent for ticket EVENT-001
✓ Observer: Ticket created - EVENT-001
=== Event Published to 2 observers ===
===============================================
```

---

## 🚀 Why This is Better

**Before:** 13 separate files across 4 folders  
**Now:** 4 simple files in 1 folder

✅ Easier to navigate  
✅ Easier to screenshot  
✅ All related code together  
✅ Still demonstrates all 4 patterns correctly  
✅ Same functionality, simpler structure

---

**Created:** February 17, 2026  
**Course:** OOAD Lab - Semester 6  
**Project:** QR Ticketing System Mini Project

---

## 📍 PATTERN 1: SINGLETON PATTERN

**Purpose:** Ensures only ONE instance of QRCodeGenerator exists throughout the application.

**Benefits:**
- Memory efficient (reuses same QR code writer)
- Global access point
- Thread-safe implementation

**📂 Location:** 
```
app/src/main/java/com/ticketing/patterns/QRCodeGenerator.java
```

**Key Code to Screenshot (Lines 1-42):**
```java
public class QRCodeGenerator {
    
    // SINGLETON: Single instance (eager initialization)
    private static final QRCodeGenerator INSTANCE = new QRCodeGenerator();
    
    // Private constructor prevents external instantiation
    private QRCodeGenerator() {
        this.qrCodeWriter = new QRCodeWriter();
    }
    
    // Public method to get the single instance
    public static QRCodeGenerator getInstance() {
        return INSTANCE;
    }
}
```

**Usage in TicketService (Line 75):**
```java
QRCodeGenerator qrGenerator = QRCodeGenerator.getInstance();
```

---

## 📍 PATTERN 2: FACTORY PATTERN

**Purpose:** Creates different types of tickets without exposing creation logic.

**Benefits:**
- Encapsulates object creation
- Easy to add new ticket types
- Reduces client code complexity

**📂 Location:**
```
app/src/main/java/com/ticketing/patterns/factory/TicketFactory.java
```

**Key Code to Screenshot (Lines 1-60):**
```java
@Component
public class TicketFactory {
    
    // FACTORY METHOD: Creates ticket based on type
    public Ticket createTicket(TicketType type, Event event) {
        Ticket ticket = new Ticket(event);
        
        switch (type) {
            case STANDARD:
                System.out.println("✓ Factory: Creating STANDARD ticket");
                break;
            case VIP:
                System.out.println("✓ Factory: Creating VIP ticket");
                break;
            case EARLYBIRD:
                System.out.println("✓ Factory: Creating EARLYBIRD ticket");
                break;
            case GROUP:
                System.out.println("✓ Factory: Creating GROUP ticket");
                break;
        }
        return ticket;
    }
}
```

**Ticket Types Enum:**
```
app/src/main/java/com/ticketing/patterns/factory/TicketType.java
```

**Usage in TicketService (Line 62):**
```java
Ticket ticket = ticketFactory.createTicket(TicketType.STANDARD, event);
```

---

## 📍 PATTERN 3: STRATEGY PATTERN

**Purpose:** Different algorithms for QR code generation can be selected at runtime.

**Benefits:**
- Defines family of algorithms
- Makes algorithms interchangeable
- Eliminates conditional statements

**📂 Locations:**

1. **Strategy Interface:**
   ```
   app/src/main/java/com/ticketing/patterns/strategy/QRCodeStrategy.java
   ```

2. **Concrete Strategy 1 (Basic):**
   ```
   app/src/main/java/com/ticketing/patterns/strategy/BasicQRCodeStrategy.java
   ```
   
3. **Concrete Strategy 2 (Detailed):**
   ```
   app/src/main/java/com/ticketing/patterns/strategy/DetailedQRCodeStrategy.java
   ```

**Key Code to Screenshot:**

**Interface (QRCodeStrategy.java):**
```java
public interface QRCodeStrategy {
    String generateQRData(Ticket ticket, Event event);
}
```

**Strategy 1 - Basic (BasicQRCodeStrategy.java):**
```java
@Component
public class BasicQRCodeStrategy implements QRCodeStrategy {
    @Override
    public String generateQRData(Ticket ticket, Event event) {
        // Creates minimal QR data with only essential info
        Map<String, String> qrData = new HashMap<>();
        qrData.put("ticketId", ticket.getId().toString());
        qrData.put("eventId", event.getId().toString());
        qrData.put("eventName", event.getName());
        return objectMapper.writeValueAsString(qrData);
    }
}
```

**Strategy 2 - Detailed (DetailedQRCodeStrategy.java):**
```java
@Component
public class DetailedQRCodeStrategy implements QRCodeStrategy {
    @Override
    public String generateQRData(Ticket ticket, Event event) {
        // Creates comprehensive QR data with all details
        Map<String, String> qrData = new HashMap<>();
        qrData.put("ticketId", ticket.getId().toString());
        qrData.put("ticketNumber", ticket.getTicketNumber());
        qrData.put("eventId", event.getId().toString());
        qrData.put("eventName", event.getName());
        qrData.put("eventDate", event.getDate().toString());
        qrData.put("eventLocation", event.getLocation());
        qrData.put("createdAt", ticket.getCreatedAt().toString());
        return objectMapper.writeValueAsString(qrData);
    }
}
```

**Usage in TicketService (Line 72):**
```java
String qrJsonData = qrCodeStrategy.generateQRData(ticket, event);
```

---

## 📍 PATTERN 4: OBSERVER PATTERN

**Purpose:** Notifies multiple listeners when tickets are created (one-to-many dependency).

**Benefits:**
- Loose coupling between subject and observers
- Observers can be added/removed dynamically
- Supports multiple subscribers

**📂 Locations:**

1. **Observer Interface:**
   ```
   app/src/main/java/com/ticketing/patterns/observer/TicketEventListener.java
   ```

2. **Subject/Publisher:**
   ```
   app/src/main/java/com/ticketing/patterns/observer/TicketEventPublisher.java
   ```

3. **Concrete Observer 1 (Email):**
   ```
   app/src/main/java/com/ticketing/patterns/observer/EmailNotificationListener.java
   ```

4. **Concrete Observer 2 (Logging):**
   ```
   app/src/main/java/com/ticketing/patterns/observer/LoggingListener.java
   ```

**Key Code to Screenshot:**

**Observer Interface (TicketEventListener.java):**
```java
public interface TicketEventListener {
    void onTicketCreated(Ticket ticket);
}
```

**Publisher (TicketEventPublisher.java - Lines 1-50):**
```java
@Component
public class TicketEventPublisher {
    
    private final List<TicketEventListener> listeners = new ArrayList<>();
    
    // Subscribe a new listener
    public void subscribe(TicketEventListener listener) {
        listeners.add(listener);
    }
    
    // Notify all observers
    public void publishTicketCreated(Ticket ticket) {
        for (TicketEventListener listener : listeners) {
            listener.onTicketCreated(ticket);
        }
    }
}
```

**Observer 1 (EmailNotificationListener.java):**
```java
@Component
public class EmailNotificationListener implements TicketEventListener {
    @Override
    public void onTicketCreated(Ticket ticket) {
        System.out.println("✓ Observer: Email sent for ticket " 
                         + ticket.getTicketNumber());
    }
}
```

**Observer 2 (LoggingListener.java):**
```java
@Component
public class LoggingListener implements TicketEventListener {
    @Override
    public void onTicketCreated(Ticket ticket) {
        System.out.println("✓ Observer: Ticket created - " 
                         + ticket.getTicketNumber());
    }
}
```

**Usage in TicketService (Line 82):**
```java
ticketEventPublisher.publishTicketCreated(ticket);
```

---

## 🎯 All Patterns Integration

**Main Integration Point:**
```
app/src/main/java/com/ticketing/service/TicketService.java
```

**Screenshot Lines 17-24 (Design Pattern Declaration):**
```java
/**
 * Demonstrates 4 Design Patterns in action:
 * 1. SINGLETON - QRCodeGenerator
 * 2. FACTORY - TicketFactory
 * 3. STRATEGY - QRCodeStrategy
 * 4. OBSERVER - TicketEventPublisher
 */
@Service
public class TicketService {
    @Autowired
    private TicketFactory ticketFactory;           // FACTORY
    
    @Autowired
    private QRCodeStrategy qrCodeStrategy;         // STRATEGY
    
    @Autowired
    private TicketEventPublisher ticketEventPublisher;  // OBSERVER
}
```

**Screenshot Lines 53-88 (generateTicket method showing all patterns):**
```java
public Ticket generateTicket(UUID eventId) throws Exception {
    System.out.println("\n========== DESIGN PATTERNS IN ACTION ==========");
    
    Event event = eventService.getEventById(eventId)
            .orElseThrow(() -> new Exception("Event not found"));

    // PATTERN 2: FACTORY PATTERN
    Ticket ticket = ticketFactory.createTicket(TicketType.STANDARD, event);
    
    // Generate ticket number
    String ticketNumber = generateTicketNumber(event);
    ticket.setTicketNumber(ticketNumber);
    ticket = ticketRepository.save(ticket);

    // PATTERN 3: STRATEGY PATTERN
    String qrJsonData = qrCodeStrategy.generateQRData(ticket, event);
    
    // PATTERN 1: SINGLETON PATTERN
    QRCodeGenerator qrGenerator = QRCodeGenerator.getInstance();
    String qrCodeImage = qrGenerator.generateQRCode(qrJsonData, 300, 300);
    ticket.setQrCodeData(qrCodeImage);
    ticket = ticketRepository.save(ticket);
    
    // PATTERN 4: OBSERVER PATTERN
    ticketEventPublisher.publishTicketCreated(ticket);
    
    System.out.println("===============================================\n");
    return ticket;
}
```

---

## 📸 Screenshot Checklist

For your OOAD lab submission, take screenshots of:

### ✅ Pattern 1 - Singleton
- [ ] QRCodeGenerator.java (full class showing singleton implementation)
- [ ] getInstance() method
- [ ] Usage in TicketService.java

### ✅ Pattern 2 - Factory
- [ ] TicketFactory.java (createTicket method with switch statement)
- [ ] TicketType.java enum
- [ ] Usage in TicketService.java

### ✅ Pattern 3 - Strategy
- [ ] QRCodeStrategy.java interface
- [ ] BasicQRCodeStrategy.java implementation
- [ ] DetailedQRCodeStrategy.java implementation
- [ ] Usage in TicketService.java

### ✅ Pattern 4 - Observer
- [ ] TicketEventListener.java interface
- [ ] TicketEventPublisher.java with subscribe/publish methods
- [ ] EmailNotificationListener.java
- [ ] LoggingListener.java
- [ ] Usage in TicketService.java

### ✅ Integration
- [ ] TicketService.java class header (showing all pattern declarations)
- [ ] generateTicket() method (showing all 4 patterns in action)
- [ ] Console output showing patterns executing (when you create a ticket)

---

## 🧪 Testing the Patterns

1. **Start the app:** Already running on port 8080
2. **Create an event:** Use frontend at http://localhost:3000/create-event.html
3. **Generate a ticket:** Use http://localhost:3000/generate-ticket-v2.html
4. **Check console output:** You'll see all 4 patterns executing:
   ```
   ========== DESIGN PATTERNS IN ACTION ==========
   ✓ Factory: Creating STANDARD ticket
   ✓ Strategy: Using DETAILED QR code generation
   ✓ QRCodeGenerator Singleton instance created
   
   === Publishing Ticket Created Event ===
   ✓ Observer: Email sent for ticket EVENT-001
   ✓ Observer: Ticket created - EVENT-001
   === Event Published to 2 observers ===
   ===============================================
   ```

---

## 📁 Quick File Navigation

All pattern files are in:
```
app/src/main/java/com/ticketing/patterns/
├── QRCodeGenerator.java          (Singleton)
├── factory/
│   ├── TicketFactory.java        (Factory)
│   └── TicketType.java
├── strategy/
│   ├── QRCodeStrategy.java       (Strategy - Interface)
│   ├── BasicQRCodeStrategy.java  (Strategy - Implementation 1)
│   └── DetailedQRCodeStrategy.java (Strategy - Implementation 2)
└── observer/
    ├── TicketEventListener.java  (Observer - Interface)
    ├── TicketEventPublisher.java (Observer - Subject)
    ├── EmailNotificationListener.java (Observer - Implementation 1)
    └── LoggingListener.java      (Observer - Implementation 2)
```

Main integration:
```
app/src/main/java/com/ticketing/service/TicketService.java
```

---

**Created:** February 17, 2026  
**Course:** OOAD Lab - Semester 6  
**Project:** QR Ticketing System Mini Project
