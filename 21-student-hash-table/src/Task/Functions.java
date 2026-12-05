package Task;

class Functions {
    Student[] tbl;
    int lim;

    public Functions(int size) {
        lim = size;
        tbl = new Student[lim];
    }

    private int getH(String n) {
        int sum = 0;
        for (int i = 0; i < n.length(); i++) {
            sum = sum + (int) n.charAt(i);
        }
        return sum % lim;
    }

    public void addS(int id, String n, int a) {
        int idx = getH(n);
        Student nS = new Student(id, n, a);
        if (tbl[idx] == null) {
            tbl[idx] = nS;
        } else {
            Student t = tbl[idx];
            while (t.nxt != null) {
                t = t.nxt;
            }
            t.nxt = nS;
        }
        System.out.println("Student Added at Index:" + idx);
    }

    public void srch(String n) {
        int idx = getH(n);
        Student t = tbl[idx];
        while (t != null) {
            if (t.n.equalsIgnoreCase(n)) {
                System.out.println("Found at Index" + idx + ": " + t);
                return;
            }
            t = t.nxt;
        }
        System.out.println("Student Not Found:");
    }
}
