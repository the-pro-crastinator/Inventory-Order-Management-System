import java.util.ArrayList;

public class ProductManager {

    private ArrayList<Product> inventory = new ArrayList<>();

    public void addProduct(Product item){
        if(findProductById(item.getProductId())==null){
            inventory.add(item);
            System.out.println("Product added successfully");
            System.out.println();
        }else{
            System.out.println("Product ID already exists, cannot add product");
        }
    }

    public Product findProductById(int id) {

        for (Product item : inventory) {

            if (item.getProductId() == id) {
                return item;
            }
        }

        return null;
    }

    public void updateProductPrice(int id, double newPrice){
        Product item = findProductById(id);
        if(item==null){
            System.out.println("Product doesn't exist");
        }else{
            item.updatePrice(newPrice);
        }
    }

    public void deleteProduct(int id){
        Product item = findProductById(id);
        if(item==null){
            System.out.println("Product doesn't exist");
        }else{
            inventory.remove(item);
            System.out.println("Product deleted successfully");
        }
    }

    public void displayAllProducts(){
        if(inventory.isEmpty()){
            System.out.println("Inventory is empty");
        }else{
            System.out.println("The total number of product(s) =" + " " + inventory.size());
            System.out.println();
            for(Product item : inventory){
                item.displayDetails();
                System.out.println();
            }
        }
    }
}