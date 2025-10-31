import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = 0;
        int longestSequence = 0;

        System.out.print("Enter numbers: ");
        int val = sc.nextInt();
        number = val;
        longestSequence = longestSequence + 1;

        while(val != 0) {
            int prevValue = val;
            val = sc.nextInt();

            if(val == 0) {
                break;
            }

            if(val == prevValue) {
                number = prevValue;
                longestSequence += 1;
            } else  {
                longestSequence = 0;
                number = val;
                longestSequence += 1;
            }
        }
        System.out.println("Longest sequence: " + longestSequence + " times " + number);
    }
}
