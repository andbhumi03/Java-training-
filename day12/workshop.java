
import java.util.Scanner;

public class workshop {

    String name;
    int count;
    int category;
    boolean birdStatus;
    workshop(String name, int count, int category, boolean status) {
        this.name = name;
        this.count = count;
        this.category = category;
        this.birdStatus = status;
    }
    public int subtotal() {
        if (category == 1) {
            return count * 1200;
        } else {
            return count * 2000;
        }
    }
    public double earlyDiscount(double subtotal) {
        if (birdStatus) {
            return subtotal * 0.10;
        }
        return 0;
    }
    public double groupDiscount(double amount) {
        if (count >= 5) {
            return amount * 0.05;
        }
        return 0;
    }
    public void printInvoice() {
        double sub = subtotal();
        double early = earlyDiscount(sub);
        double afterEarly = sub - early;
        double group = groupDiscount(afterEarly);
        double taxable = afterEarly - group;
        double gst = taxable * 0.18;
        double total = taxable + gst;

        System.out.println("WORKSHOP INVOICE");
        System.out.println("Participant Name: " + name);
        System.out.println("Category: " +
                (category == 1 ? "Student" : "Professional"));
        System.out.println("Seats: " + count);
        System.out.println("Subtotal: Rs. " + sub);
        System.out.println("Early Bird Discount: Rs. " + early);
        System.out.println("Group Discount: Rs. " + group);
        System.out.println("Taxable Amount: Rs. " + taxable);
        System.out.println("GST (18%): Rs. " + gst);
        System.out.println("Final Payable Amount: Rs. " + total);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter participant name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Invalid name!");
            return;
        }

        System.out.print("Enter number of seats (1-20): ");
        int count = scanner.nextInt();

        if (count < 1 || count > 20) {
            System.out.println("Invalid seat count!");
            return;
        }

        System.out.print("Enter category (1-Student, 2-Professional): ");
        int category = scanner.nextInt();

        if (category != 1 && category != 2) {
            System.out.println("Invalid category!");
            return;
        }

        System.out.print("Early bird? (Y/N): ");
        char status = scanner.next().toUpperCase().charAt(0);

        if (status != 'Y' && status != 'N') {
            System.out.println("Invalid early bird status!");
            return;
        }
        boolean birdStatus = (status == 'Y');
        workshop w = new workshop(name, count, category, birdStatus);
        w.printInvoice();
        scanner.close();
    }
}
