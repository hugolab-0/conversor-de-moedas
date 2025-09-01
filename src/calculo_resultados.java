import java.util.Scanner;

public class calculo_resultados {
    public static void main(String[] args) {


        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o nome da moeda de origem: ");
        String moedaDeOringem = leitor.next().toUpperCase();

        System.out.print("Digite o nome da moeda desejada: ");
        String moedaDeDesejo = leitor.next().toUpperCase();

        System.out.println("**********************************************************");

        System.out.print("moeda que você deseja: ");
        double converter = leitor.nextDouble();

        System.out.print("diga o valor da cotação: ");

        double valor = leitor.nextDouble();
        System.out.println("**********************************************************");

            double cotacao;
            cotacao = converter / valor;

        System.out.print("o valor vai ser:" + cotacao + "em seu valor escolhido");
    }
}
