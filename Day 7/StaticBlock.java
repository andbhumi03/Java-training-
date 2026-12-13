
public class StaticBlock {
    static String configMsg;

    static {
        configMsg = "Initialized";
        System.out.println("Static block excecuted");
    }

    public static void main(String [] args){
        System.out.println(configMsg);

    }
}