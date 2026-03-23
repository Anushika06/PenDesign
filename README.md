# Pen Design System (LLD)

## Overview

This project models a refillable pen system with the following requirements:

* A pen supports operations: `start()`, `write()`, `close()`
* Writing is allowed only after `start()` and before `close()`
* The pen is reusable and uses a refill
* Color is determined by the refill and can be changed
* Different pen types exist (Ball, Gel)
* Pens can have different mechanisms (Click, Cap)

---

## Design Approach

The design focuses on:

* Separation of concerns
* Extensibility
* Clear ownership of responsibilities

---

## Key Components

### 1. Pen (Abstract Class)

* Core entity representing a pen
* Maintains:

  * `Refill`
  * `PenMechanism`
  * `isReady` state
* Controls workflow:

  * `start()` → enables writing
  * `write()` → consumes ink
  * `close()` → disables writing

---

### 2. BallPen, GelPen (Concrete Classes)

* Extend `Pen`
* Override `getConsumptionRate()`
* Define how much ink is consumed per write

---

### 3. Refill (Composition)

* Represents the ink container
* Holds:

  * `color`
  * `inkLevel`
* Responsible for:

  * `consume(int amount)`

Refill is modeled as a data object since it stores state rather than behavior.

---

### 4. PenMechanism (Strategy Pattern)

```java
interface PenMechanism {
    void start();
    void close();
}
```

Implementations:

* ClickMechanism
* CapMechanism

This allows mechanism behavior to vary independently of pen type.

---

### 5. PenFactory (Factory Pattern)

```java
createPen(PenType type, MechanismType mechanism, String color)
```

Responsibilities:

* Encapsulates object creation
* Maps enums to concrete classes
* Injects dependencies (refill and mechanism)

---

### 6. Enums

```java
enum PenType { BALL, GEL }
enum MechanismType { CLICK, CAP }
```

Used for client input and factory decisions.

---

## Execution Flow

```
Client → PenFactory → Pen → (PenMechanism + Refill)
```

Example:

```java
Pen pen = PenFactory.createPen(PenType.BALL, MechanismType.CLICK, "Blue");

pen.start();
pen.write("Hello");
pen.close();
```

---

## Behavior Enforcement

* `Pen` maintains a boolean `isReady`
* Ensures:

  * `write()` cannot be called before `start()`
  * `write()` cannot be called after `close()`

---

## UML Diagram

```
====================== CLIENT ======================

                    Client
                       |
                       v
                  PenFactory


====================== FACTORY =====================

                  PenFactory
---------------------------------------------------
+ createPen(type, mechanism, color) : Pen


====================== CORE ========================

                <<abstract>>
                     Pen
---------------------------------------------------
- refill : Refill
- mechanism : PenMechanism
- isReady : boolean
---------------------------------------------------
+ start() : void
+ write(text : String) : void
+ close() : void
+ changeRefill(refill : Refill) : void
# getConsumptionRate() : int
                       ▲
           ---------------------------
           |                         |
       BallPen                   GelPen


====================== STRATEGY =====================

                <<interface>>
                PenMechanism
---------------------------------------------------
+ start() : void
+ close() : void
                       ▲
           ---------------------------
           |                         |
     ClickMechanism            CapMechanism


====================== DATA =========================

                    Refill
---------------------------------------------------
- color : String
- inkLevel : int
---------------------------------------------------
+ consume(amount : int)
```

---

## Relationships

* PenFactory → Pen: Dependency (object creation)
* Pen → Refill: Composition
* Pen → PenMechanism: Association (Strategy)
* BallPen / GelPen → Pen: Inheritance
* ClickMechanism / CapMechanism → PenMechanism: Implementation

---

## Design Principles

* Single Responsibility Principle
* Open/Closed Principle
* Strategy Pattern for interchangeable behavior
* Factory Pattern for object creation

---

## Extensibility

The system can be extended by:

* Adding new pen types (e.g., FountainPen)
* Adding new mechanisms (e.g., TwistMechanism)
* Extending refill types

