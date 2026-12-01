public class Exception_Handling {
    public static void main(String[] args) {
        try {
            int[] values = {10, 20};
            System.out.println(values[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("invalid array position");
        } catch (Exception e) {
            System.out.println("some other prb occured");
        }
        }
        }


