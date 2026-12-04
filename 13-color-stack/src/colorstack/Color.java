package colorstack;

/** One color in the stack (linked-list node). */
class Color {
    String color;
    Color next;

    public Color(String color) {
        this.color = color;
        this.next = null;
    }
}
