//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("J01", "Jewelry", 130.0, 0.1);
        Product p2 = new Product("P01", "Perfume", 50.0, 0.2);

        // Print calculation step by step
        System.out.println("Product 1: " + p1.name);
        System.out.println("Original Price: $" + p1.price);
        System.out.println("Price after Discount: $" + p1.priceAfterDiscount());
        System.out.println("Final Price with 5% VAT: $" + p1.finalPrice());
        System.out.println();

        System.out.println("Product 2: " + p2.name);
        System.out.println("Original Price: $" + p2.price);
        System.out.println("Price after Discount: $" + p2.priceAfterDiscount());
        System.out.println("Final Price with 5% VAT: $" + p2.finalPrice());
    }
}