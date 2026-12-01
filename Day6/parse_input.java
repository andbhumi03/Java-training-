public class parse_input {
    public static void main (String [] args){
        String input ="abc";
        try{
            int number =Integer.parseInt((input));
            System.out.println(number);
        }catch (NumberFormatException e){
            System.out.println("please provide digits only");
        }finally{
            System.out.println("input processing failed");
        }
    }
}
