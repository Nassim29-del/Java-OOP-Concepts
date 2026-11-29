# OOP-Concepts

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk)
![Topics](https://img.shields.io/badge/topics-12-blue)
![Status](https://img.shields.io/badge/status-complete-brightgreen)

A structured, hands-on tour of **object-oriented programming in Java**.
Each concept has its own folder with a short explanation and runnable
example programs, and builds on the ones before it, from the four
pillars of OOP to SOLID principles and design patterns.

Every example is a self-contained program with a `main` method and full
**Javadoc**, so you can read it, run it and change it on its own.

---

## 📚 Concepts

### Part 1: The four pillars

| #  | Concept | In one sentence |
|----|---------|-----------------|
| 01 | [Classes & Objects](01-Classes-and-Objects) | A class is a blueprint; an object is one thing built from it. |
| 02 | [Encapsulation](02-Encapsulation) | Keep data `private` and only let it change in valid ways. |
| 03 | [Inheritance](03-Inheritance) | A subclass reuses and extends a parent class ("is-a"). |
| 04 | [Polymorphism](04-Polymorphism) | One call, many behaviors: each object responds in its own way. |
| 05 | [Abstraction](05-Abstraction) | Show *what* an object does, hide *how* it does it. |

### Part 2: Relationships between objects

| #  | Concept | In one sentence |
|----|---------|-----------------|
| 06 | [Association](06-Association) | Objects know each other, but neither owns the other. |
| 07 | [Aggregation](07-Aggregation) | A whole *has* parts, but the parts can exist on their own. |
| 08 | [Composition](08-Composition) | A whole *owns* its parts; when it goes, they go too. |

### Part 3: Designing with abstraction

| #  | Concept | In one sentence |
|----|---------|-----------------|
| 09 | [Interfaces](09-Interfaces) | A contract that says what a class can do, not how. |
| 10 | [Abstract Classes](10-Abstract-Classes) | A partly built class with shared code and steps for subclasses to fill in. |
| 11 | [SOLID Principles](11-SOLID-Principles) | Five rules for code that is easy to change, test and extend. |
| 12 | [Design Patterns](12-Design-Patterns) | Proven, named solutions to common design problems. |

Each folder has its own README that explains the concept, lists the
examples and points out common mistakes.

---

## 🔗 Association vs aggregation vs composition

These three are easy to mix up, so here they are side by side:

| | Association | Aggregation | Composition |
|---|---|---|---|
| Relationship | uses / knows | has-a (weak) | has-a (strong), part-of |
| Who creates the part? | anyone | outside code, then passes it in | the whole, internally |
| Does the part outlive the whole? | yes | yes | no |
| Example | Doctor ↔ Patient | Team → Player | Car → Engine |

---

## ▶️ Running the examples

**Requirements:** JDK 17 or newer. Check with `java -version`.

Run any example directly from its source file, with no separate compile step:

```bash
cd 01-Classes-and-Objects
java BookDemo.java
```

Or compile first, then run:

```bash
javac BookDemo.java
java BookDemo
```

Folders 11 and 12 have one subfolder per principle or pattern:

```bash
cd 11-SOLID-Principles/2-Open-Closed
java Bad.java     # the violation
java Good.java    # the fix
```

---

## 📖 Generating the Javadoc

Every class and method is documented. To build browsable HTML docs for a file:

```bash
javadoc -d docs -package BookDemo.java
```

Then open `docs/index.html` in your browser.

---

## 🗂️ Repository structure

```
OOP-Concepts/
├── 01-Classes-and-Objects/
├── 02-Encapsulation/
├── 03-Inheritance/
├── 04-Polymorphism/
├── 05-Abstraction/
├── 06-Association/
├── 07-Aggregation/
├── 08-Composition/
├── 09-Interfaces/
├── 10-Abstract-Classes/
├── 11-SOLID-Principles/
│   ├── 1-Single-Responsibility/
│   ├── 2-Open-Closed/
│   ├── 3-Liskov-Substitution/
│   ├── 4-Interface-Segregation/
│   └── 5-Dependency-Inversion/
├── 12-Design-Patterns/
│   ├── 1-Singleton/
│   ├── 2-Factory/
│   ├── 3-Builder/
│   ├── 4-Strategy/
│   ├── 5-Observer/
│   ├── 6-Decorator/
│   └── 7-Adapter/
└── README.md
```

---

## 🧭 Suggested learning path

1. **01 → 05**: start with the four pillars, in order.
2. **09 → 10**: interfaces and abstract classes, the main tools for abstraction.
3. **06 → 08**: how objects relate to each other.
4. **11**: SOLID. Compare each `Bad.java` with its `Good.java`.
5. **12**: design patterns, which put everything above into practice.
