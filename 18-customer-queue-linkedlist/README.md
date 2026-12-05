# 18 - Customer Queue (Linked List)

Customers join a line and are served in the order they arrived. The queue is a **singly linked list with front and rear pointers (FIFO)**: `enq` adds a customer at the rear, `deq` serves the customer at the front, and `disp` shows the current line.

**Demo:** `Main` adds Ali, Babar and Saad, displays the line, serves one customer and displays the line again (no menu).

## Files
- `Customer.java` - a customer node (id, name, next)
- `Functions.java` - the queue operations (`enq`, `deq`, `disp`)
- `Main.java` - the hard-coded demo

## Run
```bash
javac -d out 18-customer-queue-linkedlist/src/Queue/*.java
java -cp out Queue.Main
```
