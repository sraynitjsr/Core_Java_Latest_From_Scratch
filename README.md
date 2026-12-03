Writing

# Structured Concurrency – JEP 533 (Seventh Preview)

A simple Java demonstration of **Structured Concurrency** using `StructuredTaskScope` and Virtual Threads.

## Overview

Structured Concurrency simplifies concurrent programming by treating multiple independent tasks as a single unit of work.

This example demonstrates running three tasks concurrently:

- Fetch User Details
- Fetch Order Details
- Fetch Payment Details

Instead of executing sequentially, all three tasks execute concurrently, reducing overall execution time.

## Technologies

- Java 27
- Structured Concurrency (JEP 533 – Seventh Preview)
- Virtual Threads
- `StructuredTaskScope`
- Method References
- Try-with-resources

## Project Structure

text

```text
.
└── MyMain.java
```

## How It Works

1. Create a `StructuredTaskScope`.
2. Submit concurrent tasks using `fork()`.
3. Wait for all tasks using `join()`.
4. Retrieve results using `get()`.
5. Automatically close the scope using try-with-resources.

## Sample Output

text

```text
User: John
Orders: Order-101, Order-102
Payments: Payment Successful
Total time: 1500 ms
```

_Execution time is approximate and depends on system overhead._

## Prerequisites

- JDK 27
- Terminal or IDE supporting Java preview features.

## Compile and Run

Compile:

bash

```bash
javac --release 27 --enable-preview MyMain.java
```

Run:

bash

```bash
java --enable-preview MyMain
```

## Key Concepts

| API | Description |
| --- | --- |
| `StructuredTaskScope.open()` | Creates a structured task scope |
| `fork()` | Starts a concurrent subtask |
| `join()` | Waits for subtasks |
| `get()` | Retrieves task results |
| `close()` | Closes the scope and ensures subtasks terminate |

## Benefits of Structured Concurrency

- Simplifies concurrent task management.
- Improves error handling.
- Supports cancellation of unfinished tasks.
- Makes task lifecycles easier to understand.
- Works naturally with Virtual Threads.

## References

- [JEP 533 – Structured Concurrency](<https://openjdk.org/jeps/533>)
- [Java StructuredTaskScope API](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/concurrent/StructuredTaskScope.html>)

## Note

Structured Concurrency is a preview feature. Preview features must be enabled during both compilation and execution.
