public class areaCalculatorOverloading {
        double area(int side){
            return side * side;
        }
        double area(double length, double breadth){
            return length * breadth;
        }
        double area(double radius){
            return 3.14 * radius * radius;
        }
        public static void main(String []args){
            areaCalculatorOverloading calculator = new areaCalculatorOverloading();
            System.out.println("Rectangle area: " + calculator.area(12, 6));
            System.out.println("Circle area: " + calculator.area(6.0));
        }
    }

