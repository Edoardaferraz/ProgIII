import java.util.ArrayList;
import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int posicao = 1; posicao <= 10; posicao++) {
            System.out.print("Informe o " + posicao + "º número inteiro: ");
            numeros.add(leitor.nextInt());
        }

        System.out.println("\nNúmeros cadastrados: " + numeros);

        int somaTotal = 0;
        for (int valor : numeros) {
            somaTotal += valor;
        }

        double mediaAritmetica = (double) somaTotal / numeros.size();
        System.out.println("Soma total: " + somaTotal);
        System.out.printf("Média dos valores: %.2f%n", mediaAritmetica);

        numeros.removeIf(valor -> valor % 2 == 0);
        System.out.println("Lista após remover os pares: " + numeros);

        leitor.close();
    }
}