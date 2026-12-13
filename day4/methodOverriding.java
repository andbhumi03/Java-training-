public class methodOverriding {
    class Base {
        void display() {
            System.out.println("Inside Base");
        }
    }
    class Derived extends Base {

        @Override
        void display() {
            System.out.println("Inside Derived");
        }
    }
    public void main(String[] args){
        Derived obj = new Derived();
        obj.display();
    }
}