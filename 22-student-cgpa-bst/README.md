# 22 - Student CGPA (BST)

Student CGPAs are stored in a **binary search tree** ordered by CGPA: smaller CGPAs go left and larger CGPAs go right, so the minimum is the leftmost node and the maximum is the rightmost node. Duplicate CGPAs are refused.

**Menu:** store a CGPA, search a CGPA, find the maximum CGPA, find the minimum CGPA, exit.

## Files
- `Student.java` - a tree node (cgpa, left, right)
- `Function.java` - the BST operations (`insert`, `search`, `findMax`, `findMin`)
- `Main.java` - the menu

## Run
```bash
javac -d out 22-student-cgpa-bst/src/Tree_Structure/*.java
java -cp out Tree_Structure.Main
```
