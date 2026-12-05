# 20 - Product Warehouse Stack

Products are stored in a warehouse as an **array stack (LIFO)**: `push` adds a product on top, `pop` moves the top product to the store, and `display` shows the warehouse from top to bottom.

**Menu:** enter a product (id, title, price), move a product, display the warehouse, exit.

## Files
- `Product.java` - a product (id, title, price)
- `Functions.java` - the stack operations (`push`, `pop`, `display`)
- `Main.java` - the menu

## Run
```bash
javac -d out 20-product-warehouse-stack/src/Stack/*.java
java -cp out Stack.Main
```
