# ⚡ Reactive Streams Operators – Enhanced Version

## 🎯 Aim
Demonstrate various **Reactive Streams Operators** with colorful and interactive output using Project Reactor in Java.

## 🧠 Key Concepts
Reactive Streams operators transform data flow in a non-blocking, asynchronous way.

### Operators Covered
| Operator | Purpose | Example Output |
|-----------|----------|----------------|
| **map()** | Transforms elements | Squares of numbers |
| **filter()** | Filters based on a condition | Even numbers |
| **flatMap()** | Expands each element | A1, A2, B1, B2 |
| **reduce()** | Combines values into one | Total sum |
| **merge()** | Merges streams | A, B, C, D |
| **zip()** | Pairs elements | Kirtan - 20 |
| **concat()** | Joins sequentially | 1, 2, 3, 4 |
| **distinct()** | Removes duplicates | 1, 2, 3, 4, 5 |
| **take()** | Takes N items | 1, 2, 3 |
| **delayElements()** | Adds async delay | One → Two → Three |

## 💻 How to Run
1. Make sure **Java 8+** and **Maven** are installed.
2. Open this folder in **VS Code** or **IntelliJ IDEA**.
3. Run `Main.java` or use Maven:  
   ```bash
   mvn compile exec:java -Dexec.mainClass=Main
   ```

## 📈 Output Preview
You'll see colorful, descriptive console messages showing how each operator works.

## 🏁 Conclusion
Reactive programming helps in building fast, asynchronous, and clean data pipelines.

---
Created with ❤️ by **Kirtan Jaiswal**
