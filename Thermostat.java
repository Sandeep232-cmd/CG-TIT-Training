import java.util.Scanner;

public class Thermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the season");
        char season = Character.toUpperCase(sc.next().charAt(0));
        System.out.println("Enter the temperature");
        int temp = sc.nextInt();

        String seasonName;
        String mode;

        if (season == 'S') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }
        } else if (season == 'W') {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
            } else if (temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }
        } else {
            System.out.println("Invalid season");
            return;
        }

        System.out.println("Season: " + seasonName + " | Temp: " + temp + " C -> Mode: " + mode);
    }
}
