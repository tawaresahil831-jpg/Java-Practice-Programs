import java.util.*;

public class reversepyramid {
    public static void main(String S[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of pyramid:");
        int n = sc.nextInt();
        System.out.println("=====+++++=====");
        for (int i = n; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
        sc.close();
    }
}
