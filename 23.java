import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("1-sonni kiriting: ");
        int a = sc.nextInt();

        System.out.print("2-sonni kiriting: ");
        int b = sc.nextInt();

        System.out.println("Yig'indi: " + (a + b));
        System.out.println("Ayirma: " + (a - b));
        System.out.println("Ko'paytma: " + (a * b));
        System.out.println("Bo'linma: " + (a / b));
    }
}
