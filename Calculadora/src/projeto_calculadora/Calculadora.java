package projeto_calculadora;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opc;

        do {
            System.out.println("- Calculadora -");
            System.out.println("Escolha:");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");

            opc = sc.nextInt();

            if (opc == 0){
                System.out.println("Saindo...");
                break;
            }

            int num1, num2, resultado;

            System.out.print("Digite um valor: ");
            num1 = sc.nextInt();
            System.out.print("Digite outro valor: ");
            num2 = sc.nextInt();

            switch (opc) {

                case 1:
                    resultado = num1 + num2;
                    System.out.println("O resultado da soma é: " + resultado);
                    break;

                case 2:
                    resultado = num1 - num2;
                    System.out.println("O resultado da subtração é: " + resultado);
                    break;

                case 3:
                    resultado = num1 * num2;
                    System.out.println("O resultado da multiplicação é: " + resultado);
                    break;

                case 4:
                    if (num2 == 0) {
                        System.out.println("Erro: Divisão por 0.");
                } else {
                        double resultado1 = (double) num1 / num2;
                        System.out.println("O resultado da divisão é: " + resultado1);
                    }
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opc != 0);

        sc.close();
    }
}