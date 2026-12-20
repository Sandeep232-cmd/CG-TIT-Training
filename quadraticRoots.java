import java.util.Scanner;
public class quadraticRoots {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a:");
        double a = sc.nextDouble();
        System.out.println("Enter b:");
        double b = sc.nextDouble();
        System.out.println("Enter c:");
        double c = sc.nextDouble();

        if(a==0){
            System.out.println("invaild input");
            sc.close();
            return;
        }
        double d = (b*b) - (4*a*c);

        if(d > 0){
            double root1 = (-b + Math.sqrt(d)) / (2*a);
            double root2 = (-b - Math.sqrt(d)) / (2*a);

            System.out.println("Discriminant:" + d);
            System.out.println("root1: " + root1 + "root2:" + root2);
        }
        else if (d == 0){
            double root = -b / (2 * a);

            System.out.println("Discriminant: " + d);
            System.out.println("Root:" + root);
        }
        else{
            System.out.println("Discriminant: " + d);
        }
        sc.close();
    }
}
