public class ProductSearchTest {

    public static void main(String[] args) {

        ProductRepository repository = new ProductRepository();

        Product product = repository.getProductById(103);

        if (product != null) {
            System.out.println("Product found:");
            System.out.println(product);
        } else {
            System.out.println("Product not found.");
        }
    }
}