package colorstack;

/** A stack (LIFO) of colors stored in a linked list. The same color cannot be added twice. */
class ColorStack {
    Color top;

    public ColorStack() {
        this.top = null;
    }

    public boolean isDuplicate(String newColor) {
        Color current = top;
        while (current != null) {
            if (current.color.equalsIgnoreCase(newColor)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void push(String color) {

        if (isDuplicate(color)) {
            System.out.println("Error: '" + color + "' is already in the stack:");
            return;
        }

        Color newNode = new Color(color);

        if (top == null) {
            top = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }
        System.out.println("Success: " + color + " added:");
    }

    public void pop() {
        if (top == null) {
            System.out.println("Stack is empty:");
            return;
        }
        System.out.println("Removed:" + top.color);
        top = top.next;
    }

    public void display() {
        if (top == null) {
            System.out.println("Stack is empty:");
            return;
        }
        System.out.println(" Current Colors:");
        Color temp = top;
        while (temp != null) {
            System.out.println("|" + temp.color + "|");
            temp = temp.next;
        }
    }
}
