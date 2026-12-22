import java.util.Scanner;

public class WaterBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Usage (kL): ");
        int usage = sc.nextInt();

        double charge;
        if (usage <= 20) {
            charge = usage * 15;
        } else if (usage <= 50) {
            charge = 20 * 15 + (usage - 20) * 28;
        } else {
            charge = 20 * 15 + 30 * 28 + (usage - 50) * 42;
        }

        if (usage < 15) {
            System.out.printf("Usage Charge: Rebate: Rs 100.00 | Total: Rs %.2f%n", charge, charge - 100);
        } else {
            double levy = usage > 60 ? charge * 12 / 100 : 0;
            System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f%n", charge, levy, charge + levy);
        }
    }
}