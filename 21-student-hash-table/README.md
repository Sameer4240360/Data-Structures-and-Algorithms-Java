# 21 - Student Hash Table

Students are stored in a **hash table with chaining**: the hash of a student's name (sum of its characters, modulo the table size) chooses the index, and students that land on the same index are linked in a chain, so a student can be found by name from the index alone.

**Menu:** add a new student (id, name, age), search a student by name, exit.

## Files
- `Student.java` - a student node (id, name, age, next)
- `Functions.java` - the hash table operations (`getH`, `addS`, `srch`)
- `indexes.java` - placeholder class from the original task
- `Main.java` - the menu

## Run
```bash
javac -d out 21-student-hash-table/src/Task/*.java
java -cp out Task.Main
```
