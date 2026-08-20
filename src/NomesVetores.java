import java.util.Scanner;

public class NomesVetores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um nome: ");
        String nome = scanner.nextLine();

        char[] letras = nome.toCharArray();

        // Troca a primeira com a última, a segunda com a penúltima...
        int inicio = 0;
        int fim = letras.length - 1;

        while (inicio < fim) {
            char temp = letras[inicio];
            letras[inicio] = letras[fim];
            letras[fim] = temp;
            inicio++;
            fim--;
        }

        System.out.print("Resultado: ");
        for (char letra : letras) {
            System.out.print(letra);
        }
        System.out.println();

        scanner.close();
    }
}
