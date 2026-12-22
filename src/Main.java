public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        Product product1 = new Product();
        product1.setName("Wireless Mouse");
        product1.setCategory("Electronics");
        product1.setPrice(8500.0);
        products[0] = product1;

        products[1] = new Product("Desk Lamp", "Furniture", 14500.0);

        Product product3 = new Product();
        product3.setName("Gel Pen Set");
        product3.setCategory("Stationery");
        product3.setPrice(1200.0);
        products[2] = product3;

        products[3] = new Product("Mechanical Keyboard", "Electronics", 42000.0);
        products[4] = new Product("Travel Mug", "Accessories", 6900.0);

        System.out.println("=====PRODUCT MANAGEMENT SYSTEM=====");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}