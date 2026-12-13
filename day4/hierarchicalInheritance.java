public class hierarchicalInheritance {
    static class Shape{
        void describe (){
            System.out.println("I am a shape");
        }
    }
    static class Circle extends Shape{
        void drawCircle(){
            System.out.println("Drawing a circle");
        }
    }
    static class Rectangle extends Shape{
        void drawRectangle(){
            System.out.println("Drawing a rectangle");
        }
    }
    public static void main(String[] args){
        Circle circle = new Circle();
        circle.describe();
        circle.drawCircle();
        Rectangle rectangle = new Rectangle();
        rectangle.describe();
        rectangle.drawRectangle();
    }
}