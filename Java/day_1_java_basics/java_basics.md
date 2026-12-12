# Java Starter Pack: Core Concepts & Quick Revision

## 1. How Java Works: JDK vs. JRE vs. JVM
Think of these three components as nested boxes (`JDK` ⊃ `JRE` ⊃ `JVM`):

* **JVM (Java Virtual Machine):** The engine that actually runs your code. It converts compiled Java **Bytecode** (`.class` files) into machine code for your specific operating system (Windows, macOS, Linux). This makes Java **"Write Once, Run Anywhere" (WORA)**.
* **JRE (Java Runtime Environment):** `JVM + Core Libraries` (such as `java.util`, `java.lang`). Contains everything needed to *run* a finished Java application, without the tools required to write or compile code.
* **JDK (Java Development Kit):** `JRE + Development Tools` (`javac` compiler, debugger, archiver). As a developer, you install the JDK.

### Execution Flow
```text
Main.java (Source Code) ──[javac Compiler]──> Main.class (Bytecode) ──[JVM]──> Machine Output
```

---

## 2. Anatomy of a Basic Java Program
Every standard Java program follows this core structure:

```java
public class Main {                          // 1. Class name MUST match Main.java
    public static void main(String[] args) { // 2. Entry point where execution starts
        System.out.println("Hello, Java!");  // 3. Prints text + a new line
    }
}
```

* **`public`:** Accessible from anywhere so the JVM can locate and execute it.
* **`static`:** Allows the JVM to invoke `main` without creating an instance of the `Main` class first.
* **`void`:** Indicates the method does not return any value.
* **`String[] args`:** Stores command-line arguments passed when launching the program.

---

## 3. Essential Data Types & Variables
Java is **statically typed**—you must declare a variable's data type before using it.

| Category | Type | Size | Example | Use Case |
| :--- | :--- | :--- | :--- | :--- |
| **Whole Numbers** | `int` | 4 bytes | `int score = 100;` | Default for integers (up to ~2.14 billion) |
| **Large Numbers** | `long` | 8 bytes | `long views = 5000000000L;` | Large integers (must end with `L`) |
| **Decimals** | `double` | 8 bytes | `double price = 19.99;` | Default for floating-point decimal math |
| **Single Character** | `char` | 2 bytes | `char grade = 'A';` | Single characters in single quotes `' '` |
| **True / False** | `boolean` | 1 bit | `boolean isLive = true;` | Logical conditions & flags |
| **Text (Object)** | `String` | Non-primitive | `String name = "Alex";` | Sequences of characters in double quotes `" "` |

### Type Casting
* **Widening (Automatic):** Smaller type $\rightarrow$ Larger type (`int x = 10; double y = x;` $\rightarrow$ `10.0`).
* **Narrowing (Manual):** Larger type $\rightarrow$ Smaller type (`double x = 9.8; int y = (int) x;` $\rightarrow$ `9`, truncates decimal).

---

## 4. Quick-Revision Core Rules
* **Integer Division Trap:** Dividing two `int` values drops the remainder/decimal (`5 / 2` evaluates to `2`). Use a decimal (`5.0 / 2`) to get `2.5`.
* **String Comparison:** Never compare `String` contents with `==` (which checks memory reference equality). Always use `.equals()`:
  ```java
  String a = "Java";
  String b = new String("Java");
  System.out.println(a.equals(b)); // true
  ```
* **Memory Basics (Stack vs. Heap):**
  * **Stack:** Stores method call frames and primitive local variables (`int`, `double`, `boolean`). Fast and automatically cleared when a method finishes.
  * **Heap:** Stores actual Objects (`new Scanner()`, `String`, arrays). Automatically cleaned up by Java's **Garbage Collector (GC)** when no longer referenced.
* **Control Flow:**
  * `if / else if / else` for conditional branching.
  * `switch` for matching a single variable against fixed values.
  * `for` loop when the number of iterations is known; `while` loop when looping until a condition changes.

---

## 5. Starter Practice Program (Input + Condition + Loop)
Save this as `StarterPractice.java` and run it in VS Code to test `Scanner`, `if-else`, and a `for` loop together:

```java
import java.util.Scanner;

public class StarterPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to print its table: ");
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Please enter a positive number.");
        } else {
            for (int i = 1; i <= 5; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
            }
        }
        sc.close();
    }
}
```