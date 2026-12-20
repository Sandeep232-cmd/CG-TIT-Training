import java.util.Scanner;
public class hotelTarifCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Room Type");
        char roomType = Character.toUpperCase(sc.next().charAt(0));
        System.out.println("Enter Number of Nights");
        int nights = sc.nextInt();

        System.out.println("Peak Season (Yes/No): ");
        boolean isPeakSeason = sc.next().equalsIgnoreCase("Yes");

        System.out.println("Weekend (Yes/No): ");
        boolean isWeekend = sc.next().equalsIgnoreCase("Yes");

        System.out.println("Breakfast (Yes/No): ");
        boolean hasBreakfast = sc.next().equalsIgnoreCase("Yes");

        double baseRate;
        switch(roomType){
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid room type");
            return;
        }

        double nightlyRate = isPeakSeason ? baseRate*1.25 : baseRate;

        if (isWeekend){
            nightlyRate += 500;
        }
        if(hasBreakfast){
            nightlyRate += 350;
        }
        
        double totalBill = nightlyRate*nights;

        System.out.println("NightlyRate " + nightlyRate);
        System.out.println("Total " + totalBill);
    }
}
