import java.util.Scanner;

public class rectangleOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Zone 1 ke coordinates:");
        System.out.print("Bottom-left x1: ");
        int x1 = sc.nextInt();
        System.out.print("Bottom-left y1: ");
        int y1 = sc.nextInt();
        System.out.print("Top-right x2: ");
        int x2 = sc.nextInt();
        System.out.print("Top-right y2: ");
        int y2 = sc.nextInt();

        System.out.println("Zone 2 ke coordinates:");
        System.out.print("Bottom-left x3: ");
        int x3 = sc.nextInt();
        System.out.print("Bottom-left y3: ");
        int y3 = sc.nextInt();
        System.out.print("Top-right x4: ");
        int x4 = sc.nextInt();
        System.out.print("Top-right y4: ");
        int y4 = sc.nextInt();

        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        System.out.println();
        if (width > 0 && height > 0) {
            System.out.println("Zones Overlap: Yes | Overlap Area: " + (width * height) + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        sc.close();
    }
}
