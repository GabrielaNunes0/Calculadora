import java.util.Locale;
import java.util.Scanner;

class Calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double valorum;
        Double valordois;
        String operacao;
        boolean continuar;

        do {
            System.out.println("Digite o valor um: ");
            valorum = scanner.nextDouble();

            System.out.println("Digite a operacao (+, -, /, *): ");
            operacao = scanner.next();

            System.out.println("Digite o valor dois: ");
            valordois = scanner.nextDouble();

            System.out.println("Resultado: " + realizarCalculo(valorum, valordois, operacao));

            continuar = verificarnovaoperacao();
        } while (continuar);

        System.out.println("Encerrando a calculadora...");
    }

    public static boolean verificarnovaoperacao() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Deseja continuar? (S ou N): ");
        return sc.nextLine().toUpperCase(Locale.ROOT).equals("S");
    }

    public static Double realizarCalculo(Double valorum, Double valordois, String operacao) {
        Double respostaCalculo = 0.0;

        switch (operacao) {
            case "+":
                respostaCalculo = valorum + valordois;
                break;
            case "-":
                respostaCalculo = valorum - valordois;
                break;
            case "*":
                respostaCalculo = valorum * valordois;
                break;
            case "/":
                respostaCalculo = valorum / valordois;
                break;
            default:
                System.out.println("Operação inválida!");
        }

        return respostaCalculo;
    }
}
