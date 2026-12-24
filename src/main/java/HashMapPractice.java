import java.util.HashMap;

public class HashMapPractice {
    public static void main(String[] args) {

        HashMap<Integer,String> products = new HashMap<>();

        products.put(101, "Keyboard");
        products.put(102, "Mouse");
        products.put(103, "Headphone");

        System.out.println(products.get(102));
        products.put(101, "Mechanical Keyboard");

        System.out.println(products.containsKey(103));
        products.remove(102);

        for (var entry : products.entrySet()) {
    System.out.println(entry.getKey() + " : " + entry.getValue());
}

System.out.println(products.size());
    }
}
