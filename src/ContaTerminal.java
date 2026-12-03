import java.util.Scanner;
import java.util.Locale;

/**
 * Simulador de Abertura de Conta Bancária via Terminal
 *
 * Desafio: Fundamentos da Plataforma Java - DIO
 * Módulo: Simulando Uma Conta Bancária Através Do Terminal/Console
 *
 * @author Enzo Vieira
 * @version 1.0
 */
public class ContaTerminal {

    public static void main(String[] args) {
        // Configurar Scanner com Locale US (ponto como separador decimal)
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {

            // 1. Obter número da agência
            System.out.print("Por favor, digite o número da agência: ");
            String agencia = scanner.next();

            // 2. Obter número da conta
            System.out.print("Por favor, digite o número da conta: ");
            int numero = scanner.nextInt();

            // 3. Obter nome do cliente (limpar buffer antes do nextLine)
            System.out.print("Por favor, digite o nome do cliente: ");
            scanner.nextLine(); // consumir \n residual do nextInt()
            String nomeCliente = scanner.nextLine();

            // 4. Obter saldo inicial
            System.out.print("Por favor, digite o saldo inicial: ");
            double saldo = scanner.nextDouble();

            // 5. Exibir mensagem final formatada
            System.out.println(); // linha em branco para separação visual
            System.out.printf(
                "Olá %s, obrigado por criar uma conta em nosso banco,%n" +
                "sua agência é %s, conta %d e seu saldo %.2f já está disponível para saque.%n",
                nomeCliente, agencia, numero, saldo
            );
        }
    }
}