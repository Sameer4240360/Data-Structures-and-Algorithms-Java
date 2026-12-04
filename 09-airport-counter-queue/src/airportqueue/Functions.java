package airportqueue;

/**
 * Airport counter queue (FIFO) stored in a linked list with a front (f) and a rear (r) pointer.
 * Passengers get a token number in the order they arrive and are processed in the same order.
 */
class Functions {
    AirPort f;     // front of the queue
    AirPort r;     // rear of the queue
    int tok;       // next token number

    public Functions() {
        f = null;
        r = null;
        tok = 1;
    }

    /** Adds a passenger at the rear of the queue and gives them a token. */
    public void enq(String n, String p) {
        AirPort a = new AirPort(n, p, tok);
        tok++;
        if (r == null) {
            f = r = a;
        } else {
            r.next = a;
            r = a;
        }
        System.out.println(" Token " + a.t + " issued to: " + a.n);
    }

    /** Serves every waiting passenger from the front until the queue is empty. */
    public void processAll() {
        if (f == null) {
            System.out.println("Empty:");
            return;
        }

        System.out.println("\n--- Started Processing ---");

        while (f != null) {
            System.out.println("Processing Token " + f.t + " | Name: " + f.n + " | Passport: " + f.p);
            f = f.next;
        }

        r = null;
        System.out.println("Counter is free!\n");
    }
}
