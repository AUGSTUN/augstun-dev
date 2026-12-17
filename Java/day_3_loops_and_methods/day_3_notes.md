# Day 3: Loops, `Scanner` & Methods

## 1. Loops (`for`, `while`, `do-while`, `break`, `continue`)

### `for` Loop (Fixed / Known Iterations)
```java
for (int i = 0; i < n; i++) {
    System.out.println("Subject " + (i + 1) + ":");
}
```
* **Init** runs once at the start; **condition** is checked before each pass; **update** runs after each pass.
* Use `System.out.print(...)` when you want items on the same line instead of `println(...)`.

### `while` Loop (Condition-Driven)
```java
int n = 456;
int rev = 0;

while (n > 0) {
    rev = rev * 10 + (n % 10); // pull last digit and shift rev left
    n /= 10;                   // chop off last digit
}
```
* Checks the condition **before** entering the loop—may run `0` times.
* `n % 10` gets the last digit; `rev * 10 + digit` builds the reversed integer without string conversion; `n /= 10` drops the last digit via integer division.
* With `while (n != 0)`, negative numbers also loop (`-456 % 10` is `-6`, `-456 / 10` is `-45`), though watch for `int` overflow near `Integer.MIN_VALUE` / `Integer.MAX_VALUE` in edge cases.

### `do-while` Loop (Runs At Least Once)
```java
int b = 0;
do {
    b++;
    System.out.println(b);
} while (b < 5);
```
* Runs the body **first**, then checks the condition—always executes at least once.

### `break` vs. `continue`
* **`break`:** exits the innermost loop immediately. Any code/checks placed *after* a triggered `break` won't run.
* **`continue`:** skips the rest of the current iteration and moves to the next loop step.

---

## 2. User Input with `Scanner`
```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
String word = sc.next(); // single token; nextLine() reads a full line
```
* Pass `Scanner` into helper methods or keep it in `main` rather than closing `new Scanner(System.in)` early inside a helper (closing `System.in` closes it globally for the run).
* Guard against `n <= 0` before dividing by `n` so you don't hit `ArithmeticException` (division by zero).

---

## 3. Methods (Functions Inside a Class)
```java
public static boolean isEven(int num) {
    return num % 2 == 0;
}

public static void printTable(int num) {
    for (int i = 1; i <= 10; i++) {
        System.out.println(i * num);
    }
}
```
* **Return type vs. `void`:** Non-`void` methods must return a matching value on **every** code path and can be used inside expressions/variables/`println`. A `void` method performs an action without returning a value (`printTable(5);`), so you can't pass its call into `System.out.println(...)`.
* **`static` helper methods:** Needed so `main` (`static`) can call them directly without instantiating an object first.
* **Method naming & overloading:** Use `camelCase` for method names; **method overloading** means same method name with **different parameter lists** (return type alone cannot overload).
* **Cast before dividing:** `(double) sum / n` avoids integer division truncating decimals.

---

## 4. Quick Interview Checklist (Day 3)
* What is the difference between `break` and `continue` inside a loop?
* Why must every path in a non-`void` method have a `return` statement, while a `void` method does not?
* Why does `(double) sum / n` behave differently from `sum / n`?
* What makes two overloaded methods valid in Java?

---

## 5. Next Session Queue (Day 4 — Arrays & Strings)
1. Arrays (`int[]`, `.length`, classic `for` vs. enhanced `for-each`, index bounds)
2. `String` immutability, `.equals()` vs. `==`, common `String` methods & `StringBuilder`
3. Drills: array min/max/sum, string reverse/palindrome check, overloaded `findMax`
