package Stack;

class Functions {
    Product[] arr = new Product[100];
    int count = 0;

    public void push(int id, String title, double price) {
        if (count < arr.length) {
            Product p = new Product(id, title, price);
            arr[count] = p;
            count++;
            System.out.println("Product Added Successful:" + title);
        } else {
            System.out.println("Full");
        }
    }

    public void pop() {
        if (count > 0) {
            int lastIndex = count - 1;
            System.out.println("Moved to Store:" + arr[lastIndex].productTitle);
            arr[lastIndex] = null;
            count--;
        } else {
            System.out.println("Warehouse Empty");
        }
    }

    public void display() {
        if (count == 0) {
            System.out.println("Warehouse Empty:");
        } else {
            System.out.println("\n--- Warehouse Status ---");
            for (int i = count - 1; i >= 0; i--) {
                System.out.println(arr[i]);
            }
        }
    }
}
