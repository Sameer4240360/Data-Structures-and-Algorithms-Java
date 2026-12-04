package studentarray;

/** Student list stored in an array (maximum 100 students) with add and delete at the front, end or any index. */
class Functions {
    Student[] stArray = new Student[100];
    int count = 0;

    /** Checks the record is valid and the ID is not used by another student. */
    private boolean validStudent(int id, String name, int age, double cgpa) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty:");
            return false;
        }
        if (age <= 0 || cgpa < 0) {
            System.out.println("Age must be positive and CGPA cannot be negative:");
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (stArray[i].id == id) {
                System.out.println("A student with this ID already exists:");
                return false;
            }
        }
        return true;
    }

    public void addStudent(int id, String name, int age, double cgpa) {
        if (count >= stArray.length) {
            System.out.println("Array Full");
            return;
        }
        if (!validStudent(id, name, age, cgpa)) return;

        stArray[count] = new Student(id, name, age, cgpa);
        count++;
        System.out.println("Student Added Successfully!");
    }

    public void displayAll() {
        if (count == 0) {
            System.out.println("Firstly Add Student");
        } else {
            System.out.println("--- All Students ---");
            for (int i = 0; i < count; i++) {
                System.out.println(stArray[i]);
            }
        }
    }

    public void displayFirst() {
        if (count > 0) {
            System.out.println("First Student: " + stArray[0]);
        } else {
            System.out.println("Empty");
        }
    }

    public void displayLast() {
        if (count == 0) {
            System.out.println("The list is empty, there is no last student.");
        } else {
            int lastIndex = count - 1;
            System.out.println("Last Student: " + stArray[lastIndex]);
        }
    }

    public void addAtFront(int id, String name, int age, double cgpa) {
        if (count >= stArray.length) {
            System.out.println("Full:");
            return;
        }
        if (!validStudent(id, name, age, cgpa)) return;

        for (int i = count; i > 0; i--) {
            stArray[i] = stArray[i - 1];
        }

        stArray[0] = new Student(id, name, age, cgpa);
        count++;
        System.out.println("Student Added at Front!");
    }

    public void addAtIndex(int index, int id, String name, int age, double cgpa) {
        if (count >= stArray.length) {
            System.out.println("Array Full");
            return;
        }
        if (index < 0 || index > count) {
            System.out.println("Invalid Index!");
            return;
        }
        if (!validStudent(id, name, age, cgpa)) return;

        for (int i = count; i > index; i--) {
            stArray[i] = stArray[i - 1];
        }

        stArray[index] = new Student(id, name, age, cgpa);
        count++;
        System.out.println("Student added at index " + index);
    }

    public void deleteAtEnd() {
        if (count > 0) {
            stArray[count - 1] = null;
            count--;
            System.out.println("Last student deleted.");
        } else {
            System.out.println("The list is already empty.");
        }
    }

    public void deleteAtFront() {
        if (count > 0) {
            for (int i = 0; i < count - 1; i++) {
                stArray[i] = stArray[i + 1];
            }

            stArray[count - 1] = null;
            count--;
            System.out.println("First student deleted.");
        } else {
            System.out.println("The list is empty.");
        }
    }
}
