public class order {
    static {
        System.out.println("1. Static Block");
    }
    {
        System.out.println("2. Instance Block");
    }// Constructor
    order() {
        System.out.println("3. Constructor");
    }
    public static void main(String[] args) {
        System.out.println("Main Method Started");
        order obj1 = new order();
        System.out.println("Creating second object");
        order obj2 = new order();
    }
}