import java.util.Scanner;
public class loanApprove {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your credit score");
        int creditScore = sc.nextInt();
        System.out.println("Enter your Annual Income");
        double annualIncome = sc.nextDouble();
        System.out.println("Enter debt ratio");
        double debtRatio = sc.nextDouble();
        String decision;

        if(creditScore <600){
            decision = "Rejected";
        }
        else if ( creditScore >= 750 && debtRatio <= 40){
            decision = "Approved (prime 9.0%)";
        }
        else if(creditScore >= 600 && creditScore <= 749 && debtRatio <= 35 && annualIncome >= 400000){
            decision = "Approved (Standard 11.5%)";
        }
        else{
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);
        sc.close();
    }
}
