import java.util.Scanner;

public class Main {
    public static void main (String[] arg){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome!");
        String nome = scanner.nextLine();

        System.out.println("Olá, " + nome + "!Seja bem vindo");

        scanner.close();


    }
}