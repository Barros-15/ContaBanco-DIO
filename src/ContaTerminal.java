import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Obrigado por escolher nosso Banco. Vamos criar sua conta agora!");
        
        System.out.println("Numero da Conta: ");
        int numeroConta = sc.nextInt();

        sc.nextLine(); //esse nextLine serve para consumir o ENTER do nextInt que é consumido e assim pulando a pergunta

        System.out.println("Numero da Agencia: ");
        String numeroAgencia = sc.nextLine();

        System.out.println("Nome do Clinte: ");
        String nomeCliente = sc.nextLine();

        System.out.println("Saldo da Conta: "); //Neste parte ela não esta conhecendo o . para separação apenas ,
        double saldoConta = sc.nextDouble();

        System.out.println("Olá " + nomeCliente + 
        ", obrigado por criar uma conta em nosso banco, sua agência é "
         + numeroAgencia + ", sua Conta é " + numeroConta + " e seu Saldo é " 
         + saldoConta + "já disponivel para saque.");
   
        sc.close(); //boas praticas aprendia em pesquisa mas sem necessidade para esse projeto
    }
}
