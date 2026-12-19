import java.util.Scanner;
public class nextDay {
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     String[] parts = sc.next().split("-");
     int day = Integer.parseInt(parts[0]);
     int month = Integer.parseInt(parts[1]);
     int year = Integer.parseInt(parts[2]);
     boolean leap;
     if(year % 4 == 0 && year % 100 != 0){
        leap = true;
     }
     else if (year % 400 == 0){
        leap = true;
     }
     else{
        leap = false;
     }

     int dayInMonth;
     if(month == 2){
        if(leap){
            dayInMonth = 29;
        }else{
            dayInMonth = 28;
        }
     }
     else if(month == 4 || month == 6 || month == 9 || month == 11){
        dayInMonth = 30;
     }
     else{
        dayInMonth = 31;
     }

     day++;

     if(day > dayInMonth){
        day = 1;
        month++;
        if(month>12){
            month = 1;
            year++;
        }
     }

     System.out.print("Next Day " + day + "-" +  month + "-" + year);
     sc.close();
    }
}
