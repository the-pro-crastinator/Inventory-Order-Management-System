import java.util.HashSet;

public class HashSetPractice {
    public static void main(String[] args) {
        HashSet<String> categories = new HashSet<>();

    categories.add("Electronics");
    categories.add("Clothing");
    categories.add("Furniture");
    categories.add("Electronics");
    categories.add("Clothing");

    for(String item : categories){
        System.out.println(item);
    }
    System.out.println();

    System.out.println("Initial size :" + " " + categories.size());
    System.out.println("Electronics exists :" + " " + categories.contains("Electronics"));
    categories.remove("Furniture");

    System.out.println();
    for(String item : categories){
        System.out.println(item);
    }

    System.out.println("Final size :" + " " + categories.size());
    }
}
