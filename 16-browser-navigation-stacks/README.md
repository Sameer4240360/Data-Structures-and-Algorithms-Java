# 16 - Browser Navigation (Two Stacks)

Browser history built with **two array stacks**: the back stack holds the visited pages (its top is the current page)
and the forward stack holds the pages you went back from. Visiting a new page clears the forward history.
The history holds at most 5 pages.

**Menu:** visit webpage, go backward, go forward, view current page.

## Run
```bash
javac -d out 16-browser-navigation-stacks/src/browsernavigation/*.java
java -cp out browsernavigation.Main
```
