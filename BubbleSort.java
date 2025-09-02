import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.swing.JOptionPane;

public class BubbleSort {
    void bubbleSort(int arr[]) {
        int n = arr.length;

        // Bubble sort a cada repetição compara o valor da posição atual do vetor com o
        // valor da próxima posição,
        // e caso seja maior ele troca a atual com a próxima, guardando a posição atual
        // em uma variável temporária auxiliar,
        // a posição atual do vetor recebendo o valor da próxima posição, e por fim a
        // próxima posição recebe o valor da variável temporária.
        // Essa repetição ocorre com dois "for", um repetindo de 0 até o tamanho do
        // vetor - 1. Já o segundo repete de 0 até o tamanho do vetor, menos o valor da
        // posição "i", menos 1.
        // Isso garante que ele percorre e ordene todo o vetor independente do tamanho
        // dele
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    System.out.printf("\nTrocou posição %dº: %d por posição %dº: %d", j, arr[j + 1], j + 1, arr[j]);
                }
    }

    // Método responsável por criar um arquivo e gravar o vetor nele
    public void gerarArquivo(int[] vet, File file) {
        try {
            BufferedWriter buffer = new BufferedWriter(new FileWriter(file));
            for (int i = 0; i < vet.length; i++) {
                buffer.write(vet[i] + " ");
                buffer.newLine();
            }
            buffer.close();
            JOptionPane.showMessageDialog(null, "Arquivo gravado com " +
                    "sucesso", "Concluído", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(),
                    "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        BubbleSort bs = new BubbleSort();
        SortedSet<Integer> collectionOrdenada = new TreeSet<>();
        int[] vetor = {2, 5, 3, 6, 78, 5, 4, 3, 8, 6, 9, 56, 3};

        File file = new File("ArquivoDeSaida.txt");

        System.out.println("+----------------------------------+");
        System.out.println("|           Prova de java          |");
        System.out.println("+----------------------------------+");

        // Adicionar os valores do vetor na collection
        for (int i = 0; i < vetor.length; i++) {
            collectionOrdenada.add(vetor[i]);
        }

        // Imprime o vetor antes da ordenação
        System.err.printf("\nVetor antes do BubbleSort: ");
        for (int i = 0; i < vetor.length; i++) {
            System.err.printf("%d, ", vetor[i]);
        }

        System.out.println("\n-----------------------------------");

        // Chama o método para ordenação
        bs.bubbleSort(vetor);

        System.out.println("\n-----------------------------------");

        // Imprime o vetor agora ordenado e adicionar a cada loop da repetição seu valor
        // a uma collectionOrdenada
        System.out.printf("\nVetor depois do BubbleSort:");
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("%d, ", vetor[i]);
        }

        // Imprime a collectionOrdenada
        System.out.printf("\ncollectionOrdenada:");
        for (Integer posicao : collectionOrdenada) {
            System.out.printf("%d, ", posicao);
        }

        bs.gerarArquivo(vetor, file);
    }
}
