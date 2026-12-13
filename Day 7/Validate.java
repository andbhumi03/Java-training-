
import java.util.Scanner;
public class Validate {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter RollNo:");
        int rollNo = sc.nextInt();
        if(rollNo < 0 ){
            System.out.println("Invalid roll number, please enter a valid roll no:");
            sc.nextInt();
        }

        System.out.println("Enter marks: ");
        double marks = sc.nextDouble();
        if(marks < 0 || marks > 100){
            System.out.println("Invalid marks, please enter valid marks: ");
            sc.nextDouble();
        }
    }
}
