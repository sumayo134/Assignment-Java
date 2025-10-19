public class Product {
    String id;
    String name;
    double price;
    double discount;

    // Constructor
    Product(String i, String n, double p, double d) {
        id = i;
        name = n;
        price = p;
        discount = d;
    }

    // Price after discount
    double priceAfterDiscount() {
        return price - (price * discount / 100);
    }

    // Final price after discount + 5% VAT
    double finalPrice() {
        return priceAfterDiscount() * 1.05;
    }
}