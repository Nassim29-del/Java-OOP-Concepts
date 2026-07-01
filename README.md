# 📄 Pre-Lab 02 — CSV Line Parser in Java

**Student:** Nasim Bidel  
**Student ID:** 41176562  
**Course:** Object-Oriented Programming (Java)  
**Lab:** Pre-Lab 02 — Week 3  
**Professor:** Paulo [Labs W1–7] / Howard [Lectures]  
**Language:** Java  

---

## 📌 Project Overview

A Java program that parses a **CSV (Comma-Separated Values)** formatted string and prints each field cleanly — stripping commas, quotes, and surrounding whitespace.

This pre-lab builds the foundation for **Lab 2**, where CSV parsing is applied to real object creation.

---

## ✨ What It Does

The `printCSVLine(String)` method reads one line of CSV text and handles three cases:

| Input Type | Example Input | Output |
|---|---|---|
| Simple fields | `This,is,a,simple,test` | `This is a simple test` |
| Fields with spaces | `This,is , a, more ,complicated,test` | `This is a more complicated test` |
| Quoted fields (with inner commas) | `"everything, so "` | `everything, so` |

---

## 🗂️ File Structure

```
PreLab02-CSV-Parser/
│
├── Prelab2.java     # CSV line parser — main implementation
└── README.md        # Project documentation (this file)
```

---

## 🔬 How the Algorithm Works

The method uses two integer pointers — `start` and `end` — to walk through the CSV string field by field.

### Step-by-step logic:

```
1. Set start = 0
2. Set end   = position of first ','

3. While there is still string left to process:

   a. If field starts with a '"' (quoted field):
        - Move start past the opening quote
        - Find the closing '"' → set as new end
        - Extract substring between quotes → trim spaces → print
        - Advance start past the closing quote and comma

   b. If field is plain text (no quote):
        - Extract substring from start to end → trim spaces → print
        - Advance start past the comma
        - Find next ',' → update end

4. Print a newline
```

---

## 🧩 Key Method

```java
public void printCSVLine(String string) {
    int start = 0;
    int end   = string.indexOf(',');

    if (end == -1) end = string.length();

    while (start < string.length()) {
        if (end <= start) end = string.length();

        if (string.charAt(start) == '"') {
            start = start + 1;
            end   = string.indexOf('"', start);
            String value = string.substring(start, end).trim();
            System.out.print(value + " ");
            start = end + 2;
            end   = string.indexOf(',', start);
            if (end == -1) end = string.length();
        } else {
            String value = string.substring(start, end).trim();
            System.out.print(value + " ");
            start = end + 1;
            end   = string.indexOf(',', start);
            if (end == -1) end = string.length();
        }
    }
    System.out.println();
}
```

---

## 💡 Sample Output

```
$ javac Prelab2.java
$ java Prelab2

This is a simple test 
This is a more complicated test 
This tests everything, so we know it works 
```

---

## ⚙️ How to Compile and Run

**Requirements:** Java JDK 8 or higher

**Compile:**
```bash
javac Prelab2.java
```

**Run:**
```bash
java Prelab2
```

---

## 📚 Concepts Demonstrated

- ✅ **String manipulation** — `indexOf()`, `substring()`, `trim()`, `charAt()`
- ✅ **CSV format parsing** — handling quoted and unquoted fields
- ✅ **Pointer-style traversal** — using `start` and `end` integers to walk a string
- ✅ **Edge case handling** — no commas, quoted fields with inner commas, extra spaces
- ✅ **Object-Oriented structure** — method inside a class, called from `main()`
- ✅ **Java I/O** — `System.out.print()` and `System.out.println()`

---

## 🔗 What This Pre-Lab Leads To

This CSV parser is the **foundation for Lab 2**, where the parsed fields will be used to create Java **objects** from a real `.csv` data file — a core concept in Object-Oriented Programming.

---

## 🛠️ Technologies Used

| Tool | Purpose |
|---|---|
| Java (JDK 8+) | Programming language |
| VS Code / IntelliJ | Code editor / IDE |
| Git & GitHub | Version control & hosting |

---

## 👩‍💻 Author

**Nasim Bidel**  
Computer Science Student — Algonquin College  
📧 [your-email@example.com]  
🔗 [Your LinkedIn Profile URL]  
🐙 [Your GitHub Profile URL]  

---

> *This project is part of the Pre-Lab 02 exercise for the Object-Oriented Programming (Java) course.*
