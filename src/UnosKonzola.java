import java.util.Scanner;

public class UnosKonzola {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi prvi broj:");
        int a = sc.nextInt();

        System.out.println("Unesi drugi broj:");
        int b = sc.nextInt();

        System.out.printf("Prvi broj je= %d, a drugi broj je= %d", a, b);
        System.out.println();
        System.out.printf("Zbroj= %d", a + b);
    }
}
