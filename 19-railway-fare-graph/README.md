# 19 - Railway Fare System (Graph)

Railway stations and the fares between them, stored as a **graph adjacency matrix**: stations are kept in an array and `f[i][j]` holds the fare between station `i` and station `j` (the same fare is stored in both directions).

**Menu:** add a station, add a fare between two stations, display the fare between two stations, display all fares from a station, exit.

## Files
- `Railway.java` - a station holder (name)
- `Functions.java` - station and fare operations (`addSt`, `addFr`, `dispFr`, `dispAllFr`)
- `Main.java` - the menu

## Run
```bash
javac -d out 19-railway-fare-graph/src/RailWay_Fair/*.java
java -cp out RailWay_Fair.Main
```
