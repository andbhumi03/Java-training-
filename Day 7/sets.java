package Day7.setAndHashset;

import java.util.HashSet;
import java.util.Set;
public class sets {
    public static void main(String [] args){
        Set <String> courses = new HashSet<>();
        System.out.println(courses.add("Java"));
        System.out.println(courses.add("python"));

        System.out.println("Set: " + courses);
        System.out.println("Contains java? " + courses.contains("Java"));
        System.out.println("count: " + courses.size());
    }
}