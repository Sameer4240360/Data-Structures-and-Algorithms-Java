package airportqueue;

/** A passenger waiting at the airport counter (linked-list node of the queue). */
class AirPort {
    String n;        // passenger name
    String p;        // passport number
    int t;           // token number
    AirPort next;

    public AirPort(String n, String p, int t) {
        this.n = n;
        this.p = p;
        this.t = t;
        this.next = null;
    }
}
