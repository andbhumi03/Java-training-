public class Throw {
    static class ageException extends Exception {
        ageException(String message) {
            super(message);
        }
    }
    public static void main(String[] args) throws ageException  {
        int age = 15;
        if (age < 10) {
            throw new ageException("invalid age");
            }
        System.out.println("eligible");
        }
    }
