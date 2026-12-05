package Tree_Structure;

class Student {
    double cgpa;
    Student l;
    Student r;

    public Student(double cgpa) {
        this.cgpa = cgpa;
        this.l = null;
        this.r = null;
    }
}
