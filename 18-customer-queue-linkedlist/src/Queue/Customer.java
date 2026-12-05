package Queue;

class Customer {
    int id;
    String name;
    Customer next;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
        this.next = null;
    }
}
