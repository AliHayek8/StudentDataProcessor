# Student Data Processor (Java)

A small Java console project that demonstrates modern Java data handling using:
- Functional Interfaces
- Lambdas
- Method References
- Stream API (`map`, `filter`, `collect`)
- Collections (`sorting`, `grouping`)
- Practical data transformation tasks (pass/fail partitioning, statistics, top Student, ID lookup)

## Features
- Format student information using custom functional interface (`StudentFormatter`)
- Use built-in functional interfaces:
  - `Supplier` (create sample data)
  - `Predicate` (pass/fail condition)
  - `Function` (convert student to display line)
  - `Consumer` (printing)
- Stream operations:
  - Filter passing students
  - Map students to names (uppercase)
  - Group students by gender
  - Partition students into pass/fail
  - Count students per group
  - Compute average per group
  - Get Top Student by average
  - Convert list to `Map<ID, Student>` for quick lookup
- Sorting using `Comparator`

## Tech Stack
- Java (Streams & Collections)
- No external libraries

## Project Structure
- `src/main/java/org/example/StudentDataProcessor.java`

## How to Run
1. Open the project in your IDE (IntelliJ / NetBeans / VS Code).
2. Run:
   - `StudentDataProcessor.main()`

### CLI (optional)
If you want to run from terminal:
```bash
javac -d out src/main/java/org/example/StudentDataProcessor.java
java -cp out org.example.StudentDataProcessor
