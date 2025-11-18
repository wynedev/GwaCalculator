import java.util.Scanner;

public class GWACALC {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {

        int amount;
        boolean isRunning = true;

        System.out.println("***** GWA CALCULATOR *****");

        System.out.print("Enter ammount of subjects: ");
        amount = scan.nextInt();

        double graded = getGrades(amount);

        System.out.println("\nYour GWA is: " + graded);
        getqualification(graded);

        scan.close();
    }

    static double getGrades(int amount) {
        double[] grades = new double[amount];
        int[] units = new int[amount];

        int unitamm = 0;
        double initcalcgrades = 0;
        double[] initcalc = new double[amount];

        for (int i = 0; i <= amount - 1; i++) {
            System.out.print((i + 1) + ". Enter your grade: ");
            grades[i] = scan.nextDouble();
            System.out.print("Enter units: ");
            units[i] = scan.nextInt();

            initcalc[i] = grades[i] * units[i];
            initcalcgrades += initcalc[i];
            unitamm += units[i];
        }
        return initcalcgrades / unitamm;
    }

    static void getqualification(double graded) {
        double[] quali = {1.50, 1.75, 2.00};

        if (graded <= quali[0]) {
            System.out.println("Congrats you are qualified for University Scholar");
        }
        else if(graded > quali[0] && graded <= quali[1]){
            System.out.println("Congrats you are qualified for College Scholar");
        }
        else if(graded > quali[1] && graded <= quali[2]){
            System.out.println("Congrats you are qualified for dean's lister");
        }
        else if(graded > quali[2]){
            System.out.println("You are not qaulified for scholarship...");
        }
    }
}
