import java.util.Scanner;

class conversor {
    public static void main(String[] args) {



        Scanner leitor = new Scanner(System.in);
            System.out.println("Conversor de moedas");

            System.out.println("**********************************************************");
            System.out.println("-----------------------------------------------------------");
        System.out.print("qual o nome da sua moeda de origem: ");
        String moedaDeOrigem = leitor.next();

        System.out.print("diga o nome da sua moeda de destino: ");
        String moedaDeDestino = leitor.next();

            System.out.println("**********************************************************");
            System.out.println("-----------------------------------------------------------");

            System.out.print("valor que você deseja converter: ");
                double converter = leitor.nextDouble();

            System.out.print("diga o valor da cotação da moeda de destino: ");
                double valor = leitor.nextDouble();

            System.out.println("**********************************************************");
            System.out.println("-----------------------------------------------------------");

                double cotacao;

                    cotacao = converter / valor;

            System.out.print("a moeda " + moedaDeOrigem + " com o valor  " + converter + " vai dar " + cotacao + " em " + moedaDeDestino );

    }
}





