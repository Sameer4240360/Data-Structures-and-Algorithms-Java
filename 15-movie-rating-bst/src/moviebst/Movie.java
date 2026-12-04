package moviebst;

/** A movie (node of the binary search tree, ordered by rating). */
class Movie {
    String t;     // title
    float rtg;    // rating
    String g;     // genre
    int y;        // year
    Movie l;      // left child
    Movie r;      // right child

    public Movie(String t, float rtg, String g, int y) {
        this.t = t;
        this.rtg = rtg;
        this.g = g;
        this.y = y;
        this.l = null;
        this.r = null;
    }

    public String toString() {
        return "[Rating: " + rtg + "| Title: " + t + "| Genre: " + g + "| Year: " + y + "]";
    }
}
