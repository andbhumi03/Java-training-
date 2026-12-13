public class StaticKeyword {
    static class Student{
        static String institute = " the tech academy" ;
        int rollNo;

        Student(int rollNo){
            this.rollNo = rollNo;

        }

        static void showInstitute(){
            System.out.println(institute);
        }
    }
    public static void main(String [] args){
        Student a = new Student(10);
        Student b = new Student(11);

        a.rollNo = 30;

        System.out.println(a.rollNo);
        System.out.println(b.rollNo);

        a.showInstitute();
        b.showInstitute();

        a.institute = "abc";

        Student.showInstitute();
    }

}
