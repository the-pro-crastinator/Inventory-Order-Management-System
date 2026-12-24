import java.util.ArrayList;

public class CollectionPractice {

    public static void main(String[] args) {

        ArrayList<String> products = new ArrayList<>();

        products.add("Keyboard");
        products.add("Mouse");
        products.add("Headphone");

        System.out.println(products.get(1));
        products.set(2, "Monitor");
        products.remove(0);
        for(String name : products){
            System.out.println(name);
        }
    }
}
