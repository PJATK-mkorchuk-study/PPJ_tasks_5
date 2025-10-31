import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int countOddNumbers = 0;
        int countEvenNumbers = 0;

        System.out.print("Enter numbers: ");
        int firstNum = sc.nextInt();

        while(firstNum != 0) {
            if(firstNum % 2 == 0) {
                countOddNumbers++;
            } else if(firstNum % 2 != 0){
                countEvenNumbers++;
            }
            firstNum = sc.nextInt();

        }

        System.out.println(countEvenNumbers == countOddNumbers);
    }
}
