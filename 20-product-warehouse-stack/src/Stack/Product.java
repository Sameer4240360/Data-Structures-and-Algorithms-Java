package Stack;

class Product {
    int productId;
    String productTitle;
    double productPrice;

    public Product(int productId, String productTitle, double productPrice) {
        this.productId = productId;
        this.productTitle = productTitle;
        this.productPrice = productPrice;
    }

    public String toString() {
        return "ID: " + productId + " | Title: " + productTitle + " | Price: " + productPrice;
    }
}
