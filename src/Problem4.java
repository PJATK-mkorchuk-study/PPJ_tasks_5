import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt();
        int x2 = sc.nextInt();
        int x3 = sc.nextInt();

        int maxHigh = Math.max(x1, Math.max(x2, x3));
        for(int i = maxHigh; i > 0; i--) {

            if(x1 >= i) {
                System.out.print("*  ");
            } else {
                System.out.print("   ");
            }
            if(x2 >= i) {
                System.out.print("*  ");
            } else {
                System.out.print("   ");
            }
            if(x3 >= i) {
                System.out.print("*  ");
            } else {
                System.out.print("   ");
            }
            System.out.println();
        }


    }
}
