import java.util.ArrayList;
import java.util.Arrays;

public class Array_List {
    public static void main(String[] args) {

        ArrayList<String> Fruits = new ArrayList<>(Arrays.asList("Mango", "banana", "orange", "kiwi", "banana"));
        System.out.println(Fruits);
        // set()
        Fruits.set(1, "Guava");
        System.out.println(Fruits);
        // get()
        System.out.println(Fruits.get(1));
        // remove(Object)
        Fruits.remove("Guava");
        System.out.println(Fruits);
        // remove(Object)
        Fruits.remove(String.valueOf("kiwi"));
        System.out.println(Fruits);
        // contains()
        System.out.println(Fruits.contains("Mango"));
        // size()
        System.out.println(Fruits.size());
        // isEmpty()
        System.out.println(Fruits.isEmpty());
        System.out.println(Fruits);
        // lastIndexOf()
        System.out.println(Fruits.lastIndexOf("orange"));
        // Another ArrayList
        ArrayList<String> MoreFruits = new ArrayList<>(Arrays.asList("Apple", "watermelon", "banana"));
        // addAll()
        Fruits.addAll(MoreFruits);
        System.out.println(Fruits);
        // removeAll()
        Fruits.removeAll(MoreFruits);
        System.out.println(Fruits);
        // retainAll():Keeps Common element
        Fruits.retainAll(MoreFruits);
        System.out.println(Fruits);
        // toArray()
        String[] array = Fruits.toArray(new String[0]);
        System.out.println(Arrays.toString(array));
    }
}