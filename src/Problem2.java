import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a1 = 2;
        int a2 = 4;
        int b1 = 1;
        int b2 = 6;


        System.out.println("enter a number: ");
        int x = sc.nextInt();
        boolean isInA = (x <= a2 && x >= a1);
        boolean isInB = (x <= b2 && x >= b1);


        System.out.println(isInA);
        System.out.println(isInB);
        System.out.println(isInA && !isInB);
        System.out.println(!isInA && isInB);
        System.out.println(isInA && isInB);
        System.out.println(isInA || isInB);
        System.out.println(isInA ^ isInB);

    }
}
