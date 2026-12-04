package studentarray;

/** One student record. */
class Student {
    int id;
    String name;
    int age;
    double cgpa;

    public Student(int id, String name, int age, double cgpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | CGPA: " + cgpa;
    }
}
