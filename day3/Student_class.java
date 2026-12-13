public class Student_class {
    private String name;
    private int roll_no;
    private String branch;
    public Student_class(String name, int roll_no){
        this.name = name;
        this.roll_no = roll_no;
    }
    public String getName(){
        return this.name;
    }
    public void changeName(String name){
        this.name = name;
    }
    public int getRoll(){
        return this.roll_no;
    }
    public void setBranch(String branch){
        this.branch = branch;
    }
    public String getBranch(){
        return this.branch;
    }
    public void displayDetail(){
        System.out.println("Name: " + getName());
        System.out.println("Roll number: " + getRoll());
        System.out.println("Branch: " + getBranch());
    }
    public static void main(String[] args){
        Student_class student_1 = new Student_class("Bhumika", 02);
        student_1.setBranch("IT");
        Student_class student_2 = new Student_class("Priya", 05);
        student_2.setBranch("ENTC");
        student_1.changeName("Rahul");
        student_1.displayDetail();
        student_2.displayDetail();
    }

}