import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Calculadora calculadora; // CRIAÇÃO DE UMA VARIAVEL TIPO CALCULADORA
        calculadora = new Calculadora();
        double numeroA;
        double numeroB;
        double resultado;
        final int ADICAO = 1;
        final int SUBTRACAO = 2;
        final int MULTIPLICACAO = 3;
        final int DIVISAO = 4;
        final int SAIR = 5;
        final int MENU = 1;
        boolean ativo = true;

        int OPCAO_ESCOLHIDA = 0;

        Scanner sc = new Scanner(System.in);

        while (OPCAO_ESCOLHIDA != 5 && ativo) {

            System.out.println("**************************");
            System.out.println("* ESCOLHA UMA OPÇÃO:     *");
            System.out.println("* 1 - ADIÇÃO             *");
            System.out.println("* 2 - SUBTRAÇÃO          *");
            System.out.println("* 3 - MULTIPLICAÇÃO      *");
            System.out.println("* 4 - DIVISÃO            *");
            System.out.println("* 5 - SAIR DO PROGRAMA   *");
            System.out.println("**************************");
            OPCAO_ESCOLHIDA = sc.nextInt();
            //System.out.println("VOCÊ ESCOLHEU A OPÇÃO: " + OPCAO_ESCOLHIDA);

            if (OPCAO_ESCOLHIDA == ADICAO) {
                System.out.println("\nVOCÊ ESCOLHEU A OPÇÃO : " + OPCAO_ESCOLHIDA);
                System.out.println("\nSEJA BEM VINDO A CALCULADORA SOMA!");
                System.out.print("\nInforme o valor do primeira parcela: ");
                numeroA = sc.nextDouble();
                System.out.print("Informe o valor da segunda parcela: ");
                numeroB = sc.nextDouble();

                resultado = calculadora.somaNumeros(numeroA, numeroB);
                System.out.println("\nSEGUE RESULTADO DA SUA OPERAÇÃO");
                System.out.println(" >>> " + numeroA + " + " + numeroB + " = " + resultado + "\n");

            } else if (OPCAO_ESCOLHIDA == SUBTRACAO) {
                System.out.println("\nVOCÊ ESCOLHEU A OPÇÃO " + OPCAO_ESCOLHIDA);
                System.out.println("\nSEJA BEM VINDO A CALCULADORA DE SUBTRAÇÃO!");
                System.out.println("\nInforme o valor do minuendo: ");
                numeroA = sc.nextInt();

                System.out.println("Informe o valor do subtraendo: ");
                numeroB = sc.nextInt();

                resultado = calculadora.subtracaoNumeros(numeroA, numeroB);
                System.out.println("\nSEGUE RESULTADO DA SUA OPERAÇÃO");
                System.out.println(" >>> " + numeroA + " - " + numeroB + " = " + resultado + "\n");

            } else if (OPCAO_ESCOLHIDA == MULTIPLICACAO) {
                System.out.println("\nVOCÊ ESCOLHEU A OPÇÃO " + OPCAO_ESCOLHIDA);
                System.out.println("\nSEJA BEM VINDO A CALCULADORA DE MULTIPLICAÇÃO!");
                System.out.println("\nInforme o primeiro fator: ");
                numeroA = sc.nextDouble();

                System.out.println("Informe o valor do segundo fator: ");
                numeroB = sc.nextDouble();

                resultado = calculadora.multiplicacaoNumeros(numeroA, numeroB);
                System.out.println("\nSEGUE RESULTADO DA SUA OPERAÇÃO");
                System.out.println(" >>> " + numeroA + " X " + numeroB + " = " + resultado + "\n");

            } else if (OPCAO_ESCOLHIDA == DIVISAO) {
                System.out.println("\nVOCÊ ESCOLHEU A OPÇÃO " + OPCAO_ESCOLHIDA);
                System.out.println("\nSEJA BEM VINDO A CALCULADORA DE DIVISÃO!");
                System.out.println("\nInforme o dividendo: ");
                numeroA = sc.nextDouble();

                System.out.println("Informe o divisor: ");
                numeroB = sc.nextDouble();

                resultado = calculadora.divisaoNumeros(numeroA, numeroB);
                System.out.println("\nSEGUE RESULTADO DA SUA OPERAÇÃO");
                System.out.println(" >>> " + numeroA + "/" + numeroB + " = " + resultado + "\n");
            } else if (OPCAO_ESCOLHIDA == SAIR) {
                System.out.println("\nVOCÊ ESCOLHEU A OPÇÃO " + OPCAO_ESCOLHIDA);
                System.out.println("ATÉ A PROXIMA!");
                ativo = false;
            } else {
                System.out.println("\nOPÇÃO INVÁLIDA! Por favor, escolha uma opção de 1 a 5!");
            }
            if (OPCAO_ESCOLHIDA >= ADICAO && OPCAO_ESCOLHIDA <= DIVISAO) {

                int continuar;
                System.out.println("*********************");
                System.out.println("DESEJA VOLTAR AO MENU INICIAL?");
                System.out.println("DIGITE 1 PARA SIM OU 2 PARA NÃO.");
                continuar = sc.nextInt();
                if (continuar == 1) {
                    ativo = true; //>>FARÁ CONTINUAR O LOOP E VAI VOLTAR AO MENU
                } else {
                    ativo = false; //>>ENCERRARÁ O LOOP E FECHANDO O PROGRAMA
                    System.out.println("ATÉ A PROXIMA!");
                }
            }
        }
        sc.close(); // FECHA O SCANNER
    }
}