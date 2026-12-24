
public class Product {

    private int productId;
    private String name;
    private double price;
    private int stockQuantity;

    public Product(int productId, String name,
                   double price, int stockQuantity) {

        if (productId <= 0) {
    throw new IllegalArgumentException("Invalid product ID");
}
        if(name == null || name.isBlank()){
    throw new IllegalArgumentException("Product name cannot be empty");
}
        if(price<=0){
    throw new IllegalArgumentException("Invalid price");
}
        if(stockQuantity<0){
    throw new IllegalArgumentException("Stock cannot be negative");
}

        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Available Stock: " + stockQuantity);
    }

    public void addStock(int quantity) {
    if(quantity>0){
        stockQuantity += quantity;
    }else{
        throw new IllegalArgumentException("Quantity invalid");
    }
}

public void sellStock(int quantity) {
    if(quantity<=0){
        throw new IllegalArgumentException("Invalid input");
    }else if(stockQuantity<quantity){
        throw new IllegalArgumentException("Not enough stock available");
    }else{
        stockQuantity -= quantity;
        System.out.println("Quantity updated successfully");
    }
}

public void updatePrice(double newPrice) {
    if(newPrice>0){
        price = newPrice;
        System.out.println("Price updated");
    }else{
        throw new IllegalArgumentException("Price must be greater than zero");
    }
}
public int getProductId() {
    return productId;
}
@Override
public String toString() {
    return "Product ID: " + productId +
           " | Name: " + name +
           " | Price: " + price +
           " | Stock: " + stockQuantity;
}
}
