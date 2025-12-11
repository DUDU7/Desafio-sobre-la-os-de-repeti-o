import java.util.Scanner;
import java.text.DecimalFormat;

public class slatal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("R$ #,##0.00");

        System.out.print("Digite o salário atual do colaborador: R$ ");
        double salarioAtual = scanner.nextDouble();

        double percentualAumento;
        if (salarioAtual <= 280.00) {
            percentualAumento = 20.0;
        } else if (salarioAtual <= 700.00) {
            percentualAumento = 15.0;
        } else if (salarioAtual <= 1500.00) {
            percentualAumento = 10.0;
        } else {
            percentualAumento = 5.0;
        }

        double valorAumento = salarioAtual * (percentualAumento / 100);
        double novoSalario = salarioAtual + valorAumento;

        double inflacao = 3.8;
        double aumentoRealPercentual = percentualAumento - inflacao;
        double aumentoRealValor = salarioAtual * (aumentoRealPercentual / 100);

        System.out.println("\n--- RESULTADO ---");
        System.out.println("Salário antes do reajuste: " + df.format(salarioAtual));
        System.out.println("Percentual de aumento aplicado: " + percentualAumento + "%");
        System.out.println("Valor do aumento: " + df.format(valorAumento));
        System.out.println("Novo salário após o aumento: " + df.format(novoSalario));
        System.out.println("Aumento real (descontando inflação de 3.8%): " + df.format(aumentoRealValor));

        scanner.close();
    }
}