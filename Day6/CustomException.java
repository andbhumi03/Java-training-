
public class CustomException {
    static class insufficientBalanceException extends Exception {
        insufficientBalanceException(String Message) {
            super(Message);

        }
    }
    public static void main(String[] args) throws insufficientBalanceException {
        int balance = 50000;
        int withdrawal = 7000;
        if (withdrawal > balance) {
            throw new insufficientBalanceException("insufficient balance");
        }
        balance = balance - withdrawal;
        System.out.println("remaining balance=" + balance);
    }
}
