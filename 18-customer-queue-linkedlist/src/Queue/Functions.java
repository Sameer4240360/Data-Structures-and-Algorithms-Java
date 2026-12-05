package Queue;

class Functions {
    Customer f;
    Customer r;

    public Functions() {
        f = null;
        r = null;
    }

    public void enq(int id, String name) {
        Customer c = new Customer(id, name);
        if (r == null) {
            f = r = c;
        } else {
            r.next = c;
            r = c;
        }
        System.out.println(" Line:" + name);
    }

    public void deq() {
        if (f == null) {
            System.out.println("Empty");
        } else {
            System.out.println("Done " + f.name);
            f = f.next;
            if (f == null) {
                r = null;
            }
        }
    }

    public void disp() {
        if (f == null) {
            System.out.println("Empty");
        } else {
            System.out.println("\n--- Current Line ---");
            Customer temp = f;
            while (temp != null) {
                System.out.println("ID: " + temp.id + " | Name: " + temp.name);
                temp = temp.next;
            }
        }
    }
}
