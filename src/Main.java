import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== CADASTRO OBRIGATORIO DE ENTRADA ==== \n" );

        System.out.println("Seja Bem Vindo! \n " );
        System.out.println("Digite seus dados \n");

        System.out.println("Nome Completo: \n ");
        String nome = scanner.nextLine();

        System.out.println("CPF: \n ");
        long cpf = scanner.nextLong();

        System.out.println("Idade: ");
        short idade = scanner.nextShort();

        System.out.println(" Peso: ");
        double peso = scanner.nextDouble();

        System.out.println( "Altura : ");
        double altura = scanner.nextDouble();

        System.out.println( "Estado Civil: ");
        String ecivil = scanner.next();



        System.out.println( " Nome: " + nome + " \n " + "CPF: " + cpf + " \n " + "Idade: " + idade + " \n " + "Peso: " + peso +" \n " + "Altura: " + altura + " \n "  + "Estado Civil: " + ecivil +
                " \n " );

        System.out.println(" ==== CADASTRO COMPLETO ====");


        scanner.close();









    }

}