public class Main {

    public static void main(String[] args) {

        // Create ProductManager
        ProductManager manager = new ProductManager();


        // Create products
        Product keyboard = new Product(
                101, "Mechanical Keyboard", 2500, 20
        );
        Product mouse = new Product(
                102, "Gaming Mouse", 1200, 35
        );
        Product headphone = new Product(103, "Cool Headphone", 1800, 10);

        // Add products to inventory
        manager.addProduct(keyboard);
        manager.addProduct(mouse);
        manager.addProduct(headphone);

        Product item = manager.findProductById(103);
        item.sellStock(3);
        item.updatePrice(2000);

        // Display all products
        manager.displayAllProducts();

        Storage<String> s1 = new Storage<>();
s1.setData("Mechanical Keyboard");

Storage<Integer> s2 = new Storage<>();
s2.setData(101);

System.out.println(s1.getData());
System.out.println(s2.getData());

    }
}
