import java.util.Scanner;

public class thix {

    public static void main(String[] args) {
        //leitura de dados - parte1
        Scanner leitor = new Scanner(System.in);
            String nome;
        System.out.println("digite seu nome");
        nome = leitor.nextLine();
        int idade;
        System.out.println("digite sua idade");
            boolean casado;

        idade = leitor.nextInt();
             System.out.println("Bem vindo(a)" + nome);
        System.out.println("sua idade é" + idade);



    }
}
