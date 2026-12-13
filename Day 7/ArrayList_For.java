import java.util.ArrayList;
import java.util.Arrays;
public class ArrayList_For {
    public static void main(String [] args){
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList("Mango", "Apple", "Banana"));
        for (int i=0;i< fruits.size();i++){
            System.out.println(fruits.get(i));
        }
    }}
