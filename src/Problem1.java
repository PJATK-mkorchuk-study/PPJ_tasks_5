public class Problem1 {
    public static void main(String[] args) {
        int num1 = 8;
        int num2 = 14;
        boolean isCmnDivisor = (num1 % 2 == 0 && num2 % 2 == 0) || ( num2 % 3 == 0|| num1 % 3 == 0)  || ( num2 % 5 == 0 && num1 % 5 == 0) ? true : false;
        System.out.println(isCmnDivisor);

    }
}
