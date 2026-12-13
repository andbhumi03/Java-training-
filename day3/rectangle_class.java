public class rectangle_class {
    private int length;
    private int breadth;
    private int Area;
    public rectangle_class(int length , int breadth){
        this.length = length;
        this.breadth=breadth;
    }
    public int getLength(){
        return this.length;
    }
    public int getBreadth(){
        return this.breadth;
    }
    public int area(){
        return this.length* this.breadth;
    }
    public static void main(String [] args){
        rectangle_class R1= new rectangle_class(3,6);
        rectangle_class R2 = new rectangle_class(4,7);
        System.out.println(R1.getBreadth());
        System.out.println(R1.getLength());
        System.out.println(R1.area());
        System.out.println(R2.getBreadth());
        System.out.println(R2.getLength());
        System.out.println(R2.area());


    }
}
