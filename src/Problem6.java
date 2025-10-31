import java.util.Random;
public class Problem6 {
    public static void main(String[] args) {

        int numberOfTrueVal = 0;
        int numTrials = 10_000_000;
        Random random = new Random();

        for(int i = 0; i < numTrials; i++){
            double a = random.nextDouble();
            double b = random.nextDouble();
            double c = random.nextDouble();

            double D = b * b - 4 * a * c;
            if(D >= 0) {
                numberOfTrueVal++;
            }
        }

        double probability = (double) numberOfTrueVal / numTrials;
        System.out.println("Number of trials: " + numTrials);
        System.out.println("Real solutions found: " + numberOfTrueVal);
        System.out.printf("Estimated probability: %.8f%n", probability);
    }
}
