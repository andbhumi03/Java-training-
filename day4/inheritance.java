
public class inheritance {
    public static void main(String[] args){
        Derived obj = new Derived();

        System.out.println(obj.num1);
    }
    public static class Base{
        int num1 = 10;
        int num2 = 20;
        void display(){
            System.out.println("inside display");
        }
        void fun(){
            System.out.println("inside fun");
        }
    }
    public static class Derived extends Base{
        int num3 = 30;
        int num4 = 40;
    }
}
