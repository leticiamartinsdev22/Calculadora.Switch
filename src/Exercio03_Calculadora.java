import javax.xml.parsers.FactoryConfigurationError;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Exercio03_Calculadora {
    public static <IOExeception extends Throwable> void main(String[] args) throws IOExeception {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== EXERCICIO 03: CALCULADORA COM SWITCH ===");
        System.out.print("Digite o primeiro numero: ");
        double n1 = sc.nextDouble();
        System.out.print("Digite o operador (+, -, *, /): ");
        char op = sc.next().charAt(0);
        System.out.print("Digite o segundo numero: ");
        double n2 = sc.nextDouble();

        double res = 0;
        String operadorStr = "";

        switch (op) {
            case '+':
                res = n1 + n2;
                operadorStr = "Soma";
                break;
            case '-':
                res = n1 - n2;
                operadorStr = "Subtracao";
                break;
            case '*':
                res = n1 * n2;
                operadorStr = "Multiplicacao";
                break;
            case '/':
                if (n2  != 0 ) {
                    res = n1 /n2;
                    operadorStr = "Divisao";
                } else {
                    System.out.println(" Erro: Divisao por zero!");
                    return;
                }
                break;
            default:
                System.out.println("Operador invalido!");
                return;
        }

        String saida = "Operacao: " + operadorStr + "\nResultado:  "+ res;
        System.out.println(saida);

        try (PrintWriter pw = new PrintWriter(new FileWriter("CALCULADORA.txt"))) {
            pw.println(saida);
            System.out.println("Arquivo CALCULADORA.txt salvo com sucesso! ");
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
}