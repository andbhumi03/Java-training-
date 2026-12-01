import java.io.IOException;
        public class IOexception {
        static void checkFile() throws  IOException{
            throw new IOException("file not found");
        }
        public static void main (String [] args ){
            try{
                checkFile();
            }
            catch(IOException e){
                System.out.println("Exception Handled:"+e.getMessage());
            }
        }
}

