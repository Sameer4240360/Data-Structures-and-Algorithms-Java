package Task;

class Student {
    int id;
    String n;
    int a;
    Student nxt;

    public Student(int id, String n, int a) {
        this.id = id;
        this.n = n;
        this.a = a;
        this.nxt = null;
    }

    public String toString() {
        return "[ID: " + id + " | Name: " + n + " | Age: " + a + "]";
    }
}
