import java.util.* ;

public class HelloWorld {

    public static class InnerHelloWorld {
        static String ras;
        static Scanner sc;
        public static void getdata(){
    System.out.println("Please kindly enter your name:");
    sc = new Scanner(System.in);
    ras = sc.nextLine();
        }
    }
    public static void main(String[] sahil) {
    System.out.println("Hey there.!!");
    System.out.println("My name is Sahil Taware.");
    InnerHelloWorld.getdata();
    System.out.println("=====*****=====");
    System.out.println("Your Entered Name Is:"+ InnerHelloWorld.ras );
    sc.close();
    }
}
