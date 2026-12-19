import java.util.Scanner;
public class deliveryCharges {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Weight(Kg)");
        double weight = sc.nextDouble();
        System.out.println("Enter the Zone(N/S/E/W)");
        char zone = sc.next().charAt(0);
        System.out.println("Hazardous(Yes/No)");
        String hazardous = sc.next();
        System.out.println("Priority(Yes/No)");
        String priority = sc.next();
        
        double rate = 0;

        if(zone == 'N'){
            rate = 12;
        }
        else if(zone == 'S'){
            rate = 15;
        }
        else if (zone == 'E'){
            rate = 18;
        }
        else if(zone == 'W'){
            rate =14;
        }
        else{
            System.out.println("invalid zone");
        }
        double base = weight*rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if(weight > 50){
            heavyFee = base*0.10;
        }
        if(hazardous.equalsIgnoreCase("Yes")){
            hazardFee = 500;
        }
        double total = base + heavyFee + hazardFee;
        if(priority.equalsIgnoreCase("Yes")){
            total = total *1.25;
        }

        System.out.println("Zone Base Charge " + base);
        System.out.println("Heavy Fee " + heavyFee);
        System.out.println("Hazard Fee " + hazardFee);
        System.out.println("Priority Total "+ total);

        sc.close();
    }
}
