package Tree_Structure;

import java.util.Scanner;

class Function {
    Student root;
    Scanner s;

    public Function() {
        root = null;
        s = new Scanner(System.in);
    }

    void insert() {
        System.out.print("Enter cgpa:");
        double cgpa = s.nextDouble();
        s.nextLine();
        Student newNode = new Student(cgpa);
        if (root == null) {
            root = newNode;
            System.out.println("Stored:");
            return;
        }
        Student t = root;
        Student parent = null;
        while (t != null) {
            parent = t;
            if (cgpa == t.cgpa) {
                System.out.println("CGPA already exists");
                return;
            } else if (cgpa > t.cgpa) {
                t = t.r;
            } else {
                t = t.l;
            }
        }
        if (cgpa > parent.cgpa) {
            parent.r = newNode;
        } else {
            parent.l = newNode;
        }
        System.out.println("Stored:");
    }

    void search() {
        if (root == null) {
            System.out.println("empty");
            return;
        }
        System.out.print("Enter searched cgpa:");
        double cgpa = s.nextDouble();
        s.nextLine();
        Student t = root;
        while (t != null) {
            if (cgpa == t.cgpa) {
                System.out.println("Found:");
                return;
            }
            if (cgpa > t.cgpa)
                t = t.r;
            else
                t = t.l;
        }
        if (t == null) {
            System.out.println("Not found:");
        }
    }

    void findMax() {
        if (root == null) {
            System.out.println("empty");
            return;
        }
        Student t = root;
        while (t.r != null) {
            t = t.r;
        }
        System.out.println("Maximum CGPA:" + t.cgpa);
    }

    void findMin() {
        if (root == null) {
            System.out.println("empty");
            return;
        }
        Student t = root;
        while (t.l != null) {
            t = t.l;
        }
        System.out.println("Minimum CGPA:" + t.cgpa);
    }
}
