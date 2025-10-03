import java.util.Scanner;

public class giaiptbac2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a == 0){
            if(b == 0 && c == 0) {
                System.out.println("Vô số nghiệm");
            }
            else if (b ==0 && c != 0) {
                System.out.println("Vô nghiệm");
            }
            else {
                System.out.printf("%.2f", (double)-c/b);
            }
        }else {

            double delta = b * b - 4 * a * c;
            if (delta < 0) {
                System.out.println("Vô ngiệm");
            } else if (delta == 1) {
                System.out.println((double) -b / 2 * a);
            } else {
                double x1 = Math.sqrt((-b + Math.sqrt(delta)) / 2 * a);
                double x2 = Math.sqrt((-b - Math.sqrt(delta)) / 2 * a);
                System.out.printf("%.2f, %.2f", x1, x2);
            }
        }
    }
}
