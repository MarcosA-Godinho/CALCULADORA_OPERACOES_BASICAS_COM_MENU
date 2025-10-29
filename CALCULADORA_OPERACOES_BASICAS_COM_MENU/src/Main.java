import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Calculadora calculadora; // CRIAÇÃO DE UMA VARIAVEL TIPO CALCULADORA
        calculadora = new Calculadora();
        int parcelaA;
        int parcelaB;
        int resultado;
        final int ADICAO = 1;
        final int SUBTRACAO = 2;


        int OPCAO_ESCOLHIDA = 0;

        Scanner sc = new Scanner(System.in);

        while (OPCAO_ESCOLHIDA != 3) {

            System.out.println("**************************");
            System.out.println("* ESCOLHA UMA OPÇÃO:     *");
            System.out.println("* 1 - ADIÇÃO             *");
            System.out.println("* 2 - SUBTRAÇÃO          *");
            System.out.println("* 3 - SAIR DO PROGRAMA   *");
            System.out.println("**************************");
            OPCAO_ESCOLHIDA = sc.nextInt();

            if (OPCAO_ESCOLHIDA == ADICAO) {
                System.out.println("OPÇÃO ESCOLHIDA: " + OPCAO_ESCOLHIDA);
                System.out.print("Informe o valor da parcela A: ");
                parcelaA = sc.nextInt();
                System.out.print("Informe o valor da parcela B: ");
                parcelaB = sc.nextInt();

                resultado = calculadora.somaInteiros(parcelaA, parcelaB);
                System.out.println("\n " + parcelaA + " + " + parcelaB + " = " + resultado + "\n");

            } else if (OPCAO_ESCOLHIDA == SUBTRACAO) {
                System.out.println("Informe o valor da parcela A: ");
                parcelaA = sc.nextInt();

                System.out.println("Informe o valor da parcela B: ");
                parcelaB = sc.nextInt();

                resultado = calculadora.subtracaoInteiros(parcelaA, parcelaB);
                System.out.println("\n " + parcelaA + " - " + parcelaB + " = " + resultado + "\n");

            }

        }
    }
}