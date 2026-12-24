import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour : ");
        int hour = sc.nextInt();
        System.out.print("Enter departure minute : ");
        int minute = sc.nextInt();
        System.out.print("Enter travel duration in minutes: ");
        int duration = sc.nextInt();
        sc.close();

        int total = hour * 60 + minute + duration;
        int days = total / 1440;
        int remaining = total % 1440;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
        remaining / 60, remaining % 60, days);
    }
}
