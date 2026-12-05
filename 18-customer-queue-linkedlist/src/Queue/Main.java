package Queue;

public class Main {
    public static void main(String[] args) {
        Functions q = new Functions();

        q.enq(1, "Ali");
        q.enq(2, "Babar");
        q.enq(3, "Saad");

        q.disp();
        q.deq();
        q.disp();
    }
}
