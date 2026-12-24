import java.util.Scanner;

public class ExactChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter paid amount: ");
        int paid = sc.nextInt();

        System.out.print("Enter ticket fare: ");
        int fare = sc.nextInt();
        sc.close();

        if (paid < fare) {
            System.out.println("Insufficient amount. Pay Rs " + (fare - paid) + " more.");
            return;
        }

        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        String separator = "";

        for (int note : notes) {
            int count = change / note;
            change %= note;

            if (count > 0) {
                System.out.print(separator + note + "x" + count);
                separator = " | ";
            }
        }
    }
}