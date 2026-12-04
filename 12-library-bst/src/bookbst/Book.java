package bookbst;

/** A book (node of the binary search tree, ordered by book ID). */
class Book {
    int id;
    String t;        // title
    String a;        // author
    boolean av;      // available?
    Book l;          // left child
    Book r;          // right child

    public Book(int id, String t, String a, boolean av) {
        this.id = id;
        this.t = t;
        this.a = a;
        this.av = av;
        this.l = null;
        this.r = null;
    }

    public String toString() {
        String s = av ? "Yes" : "No";
        return "[ID:" + id + " | T:" + t + " | A:" + a + " | Avail:" + s + "]";
    }
}
