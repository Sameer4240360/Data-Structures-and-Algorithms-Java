package RailWay_Fair;

class Functions {
    String[] s;
    int[][] f;
    int c;
    int lim;

    public Functions(int size) {
        lim = size;
        s = new String[lim];
        f = new int[lim][lim];
        c = 0;
    }

    private int getI(String n) {
        for (int i = 0; i < c; i++) {
            if (s[i].equalsIgnoreCase(n))
                return i;
        }
        return -1;
    }

    public void addSt(String n) {
        if (c == lim) {
            System.out.println("No limit:");
            return;
        }
        if (getI(n) != -1) {
            System.out.println("Station already exists:");
            return;
        }
        s[c] = n;
        c++;
        System.out.println("Station Added:");
    }

    public void addFr(String s1, String s2, int fr) {
        int i1 = getI(s1);
        int i2 = getI(s2);
        if (i1 != -1 && i2 != -1) {
            f[i1][i2] = fr;
            f[i2][i1] = fr;
            System.out.println("Fair Added:");
        } else {
            System.out.println("not found:");
        }
    }

    public void dispFr(String s1, String s2) {
        int i1 = getI(s1);
        int i2 = getI(s2);
        if (i1 != -1 && i2 != -1) {
            if (f[i1][i2] > 0) {
                System.out.println("Fair from " + s1 + " to " + s2 + " is: Rs " + f[i1][i2]);
            } else {
                System.out.println("No fair:");
            }
        } else {
            System.out.println("Station not found:");
        }
    }

    public void dispAllFr(String s1) {
        int i1 = getI(s1);
        if (i1 != -1) {
            System.out.println(" Fair from" + s1);
            boolean found = false;
            for (int j = 0; j < c; j++) {
                if (f[i1][j] > 0) {
                    System.out.println("To " + s[j] + " -> Rs " + f[i1][j]);
                    found = true;
                }
            }
            if (!found)
                System.out.println("No fair:");
        } else {
            System.out.println("Station not found:");
        }
    }
}
