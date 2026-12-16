# Day 2: Java Operators, Control Flow & Formatted Output

## 1. Operators Cheat Sheet

### Arithmetic (`+`, `-`, `*`, `/`, `%`)
* **Integer division chops decimals:** `7 / 2` gives `3`, not `3.5`. Divide by `2.0` or cast `(double) a / b` to preserve decimals.
* **Modulo (`%`) gives the remainder:**
  * `n % 2 == 0` -> checks if `n` is even.
  * `n % 10` -> extracts the last digit of `n`.
* **String concatenation trap:** `"Score: " + 10 + 20` evaluates left-to-right as `"Score: 1020"`. Use `"Score: " + (10 + 20)` -> `"Score: 30"`.

### Unary & Compound Assignment (`++`, `--`, `+=`, `-=`, `*=`, `/=`, `%=`)
* `++x` (prefix): increments **first**, then uses the new value.
* `x++` (postfix): uses the **current** value first, then increments.
* Keep `++` / `--` on their own lines in real code to avoid confusion.
* `x += 5` adds `5` to `x` (and automatically handles narrowing casts on types like `byte`/`short`).

### Relational & Logical (`==`, `!=`, `<`, `<=`, `>`, `>=`, `&&`, `||`, `!`)
* Relational operators always evaluate to `boolean` (`true` or `false`).
* **Primitives vs. Strings:** Use `==` for primitives (`int`, `double`, `char`, `boolean`). Use `.equals()` to compare `String` text content.
* **Short-circuiting (`&&` and `||`):**
  * `A && B`: if `A` is `false`, Java skips `B`.
  * `A || B`: if `A` is `true`, Java skips `B`.
  * Safe null check pattern: `str != null && !str.isEmpty()`

### Ternary Operator (`? :`)
Compact one-liner for simple `if-else` assignments:
```java
String status = (age >= 18) ? "Adult" : "Minor";
```

---

## 2. Conditionals (`if / else if / else` & `switch`)

### `if / else if / else`
* Evaluates top-to-bottom and runs **only the first matching branch**.
* Put stricter/higher ranges first (`>= 90` before `>= 75`).
* Always wrap blocks in `{}` braces.

```java
if (cgpa >= 9.0) {
    grade = 'A';
} else if (cgpa >= 7.5) {
    grade = 'B';
} else if (cgpa >= 6.5) {
    grade = 'C';
} else {
    grade = 'F';
}
```

### Modern `switch` Expression (`->`)
* Uses `->` instead of `:` — **no `break;` needed** (prevents accidental fall-through).
* Can return a value directly into a variable (requires a `;` after the closing `}`).
* Multiple matching cases can share one line: `case 1, 7 -> "Weekend";`
* For multi-line logic inside an arm, use `{ ... }` with `yield`:

```java
String remark = switch (grade) {
    case 'A' -> "WELL DONE";
    case 'B' -> "Good";
    case 'C' -> "Meh";
    case 'F' -> "Need improvement";
    default  -> "Invalid grade";
};
```

---

## 3. Formatted Printing (`System.out.printf`)
Plugs variables into placeholders in exact left-to-right order:
* `%.2f` -> floating-point number rounded to **2 decimal places**
* `%d` -> integer (`int`, `long`)
* `%c` -> single character (`char`)
* `%s` -> `String`
* `%n` -> newline (since `printf` does not add a newline automatically)

```java
System.out.printf("Avg: %.2f | CGPA: %.2f | Grade: %c%n", avg, cgpa, grade);
```

---

## 4. Quick Interview Checklist (Day 2)
* Why does `80 + 70 + 60 / 3` give the wrong average? *(Operator precedence: `/` runs before `+` unless grouped with `(sub1 + sub2 + sub3) / 3.0`.)*
* What is the difference between `=` and `==`? *(Assignment vs. equality comparison.)*
* Why is `&&` called short-circuit AND? *(Stops evaluating as soon as the left side is `false`.)*
* How is modern `switch` (`->`) safer than classic `switch` (`:`)? *(No fall-through bugs without `break`, and it works as an expression.)*
* Java naming rule: file name must match the `public class` name in `PascalCase` (e.g., `Operator.java` -> `public class Operator`).

---

## 5. Next Session Queue
1. **Loops:** `for`, `while`, `do-while`, `break`, `continue`
2. **Methods:** parameters, return types, `void`, method overloading
3. **Refactor `CGPA_Calc_MiniProject`:** split average, CGPA, and grade logic into clean helper methods and loop over multiple students.
