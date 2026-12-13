import java.util.Scanner;
public class Salary_processor {
    public String Trainer_name;
    public int base_salary;
    public int Working_days;
    public int present_days;
    public int leave_days;
    Salary_processor(String name , int salary , int working_days, int present_days, int Leave_days){
        this.Trainer_name=name;
        this.base_salary=salary;
        this.Working_days=working_days;
        this.present_days=present_days;
        this.leave_days= leave_days;
    }
    public int payableDays(){
        return present_days+leave_days;
    }
    public double Daily_rate(){
        return base_salary/Working_days;
    }
    public double attendancePercentage() {
        return (double) payableDays() / Working_days * 100;
    }
    public double gross_payable(){
        return Daily_rate()*payableDays();
    }
    public double penalty()
    {
        if(attendancePercentage()<75){
            return base_salary*0.02;
        }
        return 0;
    }
public double finalpayable(){
        return gross_payable()-penalty();
}
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double totalPayout = 0;
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nTrainer " + i);
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter base salary: ");
            int salary = sc.nextInt();
            System.out.print("Enter working days: ");
            int working = sc.nextInt();
            System.out.print("Enter present days: ");
            int present = sc.nextInt();
            System.out.print("Enter paid leave: ");
            int leave = sc.nextInt();
            sc.nextLine();
            Salary_processor t = new Salary_processor(name, salary, working, present, leave);
            double payable = t.finalpayable();
            totalPayout += payable;
            System.out.println("Trainer: " + name);
            System.out.println("Final Salary: " + payable);
        }
        System.out.println("Total Payout: " + totalPayout);
        sc.close();
    }
}

