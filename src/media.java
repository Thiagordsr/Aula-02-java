import java.util.Scanner;

public class media {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite seu primeiro nuemero: ");
      double n1 = scanner.nextDouble();
        System.out.print("digite seu segundo numero: ");
        double n2 = scanner.nextDouble();
        double media = (n1 + n2)/ 2;
        System.out.print("sua media é:" + media);
        scanner.close();



    }
}