import java.util.Scanner;

public class ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fragile? (yes/no): ");
        String fragile = sc.next();
        System.out.print("Perishable? (yes/no): ");
        String perishable = sc.next();
        System.out.print("Express? (yes/no): ");
        String express = sc.next();
        System.out.print("Distance in km: ");
        int distance = sc.nextInt();
        sc.close();

        int score = 0;
        if (fragile.equalsIgnoreCase("yes")) score += 40;
        if (perishable.equalsIgnoreCase("yes")) score += 50;
        if (express.equalsIgnoreCase("yes")) score += 30;
        if (distance > 200) score += 20;

        String tier;
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }
}
