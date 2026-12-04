package browsernavigation;

/**
 * Browser history using two array stacks: the back stack holds visited pages
 * (the top is the current page) and the forward stack holds pages you went back from.
 */
class BrowserNavigation {
    String[] backStack;
    String[] forwardStack;

    int backTop;
    int forwardTop;
    int capacity;

    public BrowserNavigation(int size) {
        this.capacity = size;
        backStack = new String[size];
        forwardStack = new String[size];
        backTop = -1;
        forwardTop = -1;
    }

    public void visitPage(String url) {
        if (backTop == capacity - 1) {
            System.out.println(" STACK FULL (history holds at most " + capacity + " pages)");
        } else {
            backTop++;
            backStack[backTop] = url;
            forwardTop = -1;    // visiting a new page clears the forward history
            System.out.println(" Visited:" + url);
        }
    }

    public void goBack() {
        if (backTop <= 0) {
            System.out.println(" No history");
        } else {
            forwardTop++;
            forwardStack[forwardTop] = backStack[backTop];
            backStack[backTop] = null;

            backTop--;

            System.out.println(" Went Back to: " + backStack[backTop]);
        }
    }

    public void goForward() {
        if (forwardTop == -1) {
            System.out.println(" No forward history.");
        } else {
            backTop++;
            backStack[backTop] = forwardStack[forwardTop];
            forwardStack[forwardTop] = null;
            forwardTop--;

            System.out.println("Forward to: " + backStack[backTop]);
        }
    }

    public void viewCurrentPage() {
        if (backTop == -1) {
            System.out.println(" Browser is empty");
        } else {
            System.out.println(" Current Page: " + backStack[backTop]);
        }
    }
}
