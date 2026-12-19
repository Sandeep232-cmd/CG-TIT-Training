import java.util.Scanner;
public class incomeTaxCalculator{
    public static void main (String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your income");
        double income = sc.nextDouble();
        double basetax = 0;

        if(income <= 300000 ){
            basetax = 0;
        }
        else if(income <= 700000){
            basetax =(income - 300000)*0.05;
        }
        else if(income <= 1200000){
            basetax = 400000*0.05 +(income - 700000)*0.10;
        }
        else{
            basetax = 400000*0.05 + 500000*0.10 +(income - 1200000)*0.15;
        }
        double cess = basetax*0.04;
        double totalTax = basetax+cess;
        double netIncome = income-totalTax;

        System.out.println("Base Tax " +  basetax);
        System.out.println("Cess " + cess);
        System.out.println("Total tax " + totalTax);
        System.out.println("Net Income " + netIncome);

        sc.close();
    }
}