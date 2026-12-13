public class paymentPolymorphism {
    static class Payment {
        void pay(double amount){
            System.out.println("Generic payment: " + amount);
        }
    }
    static class CardPayment extends Payment{
        @Override
        void pay(double amount){
            System.out.println("Paid by card: " + amount);
        }
    }
    static class UpiPayment extends Payment{
        @Override
        void pay(double amount){
            System.out.println("Paid by Upi: " + amount);
        }
    }
    public static void main(String [] args){
        Payment payment;
        payment = new CardPayment();
        payment.pay(1500);
        payment = new UpiPayment();
        payment.pay(750);
    }
}