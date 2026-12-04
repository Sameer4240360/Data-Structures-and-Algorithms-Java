package moviebst;

/** Movies stored in a binary search tree keyed by rating (each rating can be used only once). */
class Functions {
    Movie rt;    // root of the tree

    public Functions() {
        rt = null;
    }

    /** Returns the movie with exactly this rating, or null. */
    private Movie fnd(float rtg) {
        Movie temp = rt;
        while (temp != null) {
            if (temp.rtg == rtg) return temp;
            if (rtg < temp.rtg) temp = temp.l;
            else temp = temp.r;
        }
        return null;
    }

    public void add(String t, float rtg, String g, int y) {
        if (fnd(rtg) != null) {
            System.out.println("Rating already exists:");
            return;
        }
        rt = addR(rt, t, rtg, g, y);
        System.out.println("Movie Added:");
    }

    private Movie addR(Movie n, String t, float rtg, String g, int y) {
        if (n == null) return new Movie(t, rtg, g, y);

        if (rtg < n.rtg) n.l = addR(n.l, t, rtg, g, y);
        else if (rtg > n.rtg) n.r = addR(n.r, t, rtg, g, y);

        return n;
    }

    public void search(float rtg) {
        Movie m = fnd(rtg);
        if (m != null) {
            System.out.println("Found:" + m);
        } else {
            System.out.println("not found");
        }
    }

    public void asc(Movie n) {
        if (n != null) {
            asc(n.l);
            System.out.println(n);
            asc(n.r);
        }
    }

    public void desc(Movie n) {
        if (n != null) {
            desc(n.r);
            System.out.println(n);
            desc(n.l);
        }
    }

    public void maxRtg() {
        if (rt == null) {
            System.out.println("No movies yet:");
            return;
        }
        Movie temp = rt;
        while (temp.r != null) temp = temp.r;
        System.out.println("Highest Rated:" + temp);
    }

    public void minRtg() {
        if (rt == null) {
            System.out.println("No movies yet:");
            return;
        }
        Movie temp = rt;
        while (temp.l != null) temp = temp.l;
        System.out.println("Lowest Rated:" + temp);
    }
}
