package bookbst;

/** Library stored in a binary search tree keyed by book ID. */
class Lib {
    Book rt;    // root of the tree

    public Lib() {
        rt = null;
    }

    /** Returns the book with this ID, or null. */
    private Book fnd(int id) {
        Book n = rt;
        while (n != null) {
            if (id == n.id) return n;
            n = (id < n.id) ? n.l : n.r;
        }
        return null;
    }

    public void add(int id, String t, String a, boolean av) {
        if (fnd(id) != null) {
            System.out.println("ID exist:");
            return;
        }
        rt = addR(rt, id, t, a, av);
        System.out.println("Added:");
    }

    private Book addR(Book n, int id, String t, String a, boolean av) {
        if (n == null) return new Book(id, t, a, av);
        if (id < n.id) n.l = addR(n.l, id, t, a, av);
        else if (id > n.id) n.r = addR(n.r, id, t, a, av);
        return n;
    }

    /** Prints all books by this author (in ID order) and returns how many were found. */
    public int listA(Book n, String a) {
        if (n == null) return 0;
        int found = listA(n.l, a);
        if (n.a.equalsIgnoreCase(a)) {
            System.out.println(n);
            found++;
        }
        return found + listA(n.r, a);
    }

    public int cntAv(Book n) {
        if (n == null) return 0;
        int c = (n.av) ? 1 : 0;
        return c + cntAv(n.l) + cntAv(n.r);
    }

    /** Prints all books with ID between mn and mx (in ID order) and returns how many were found. */
    public int inRng(Book n, int mn, int mx) {
        if (n == null) return 0;
        int found = inRng(n.l, mn, mx);
        if (n.id >= mn && n.id <= mx) {
            System.out.println(n);
            found++;
        }
        return found + inRng(n.r, mn, mx);
    }

    public void displayAuthorsWithBooks(Book n) {
        if (n == null) {
            return;
        }
        displayAuthorsWithBooks(n.l);
        System.out.println("Author:" + n.a);
        System.out.println("Book Id:" + n.id);
        displayAuthorsWithBooks(n.r);
    }
}
