import java.util.*;

public class patterns {
    public static void main(String S[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of pyramid:");
        int n = sc.nextInt();
        System.out.println("=====+++++=====");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
        sc.close();
    }
}
