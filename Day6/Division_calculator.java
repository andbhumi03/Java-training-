public class Division_calculator {

    static class DivisionbyZeroException extends Exception {
        DivisionbyZeroException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) throws DivisionbyZeroException {

        int a = 10;
        int b = 0;

        if (b == 0) {
            throw new DivisionbyZeroException("cannot divide by zero");
        }

        int result = a / b;

        System.out.println("result " + result);
    }
}