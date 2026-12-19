import java.util.Scanner;
public class clockAngle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String[] parts = sc.next().split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hourAngle = (hour % 12)*30 + minute*0.5;
        double minuteAngle = minute*6;

        double angle = hourAngle - minuteAngle;
        if(angle < 0){
            angle = -angle;
        }
        if(angle > 180){
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute + "->" + angle + "degrees" );
        sc.close();
    }
} 
