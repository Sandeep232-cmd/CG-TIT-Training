public class MarkesCalculator {
    public static void main(String[] args) {
        int m1 = 92, m2 = 88, m3 = 90;

        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;
        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.println("Percentage:"+ percentage + "Score :" + score + "Standing:"+ standing);
    }
}