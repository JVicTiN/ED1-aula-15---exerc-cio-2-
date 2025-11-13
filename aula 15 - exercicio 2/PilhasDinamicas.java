import java.util.LinkedList;
import java.util.Random;

public class PilhasDinamicas {
    
    public static void main(String[] args) {

        LinkedList<Integer> pilha1 = new LinkedList<>();
        LinkedList<Integer> pilha2 = new LinkedList<>();
        LinkedList<Integer> pilha3 = new LinkedList<>();

        Random rand = new Random();

        for (int i = 0; i < 100; i++) {
            int n = rand.nextInt(9) + 1;

            if (n >= 1 && n <= 3) {
                pilha1.push(n);
            } else if (n >= 4 && n <= 6) {
                pilha2.push(n);
            } else {
                pilha3.push(n);
            }
        }

        System.out.println("=== PILHAS APÓS A FASE 1 ===");
        imprimirPilhas(pilha1, pilha2, pilha3);
        System.out.println();


        for (int i = 0; i < 100; i++) {

            int sorteio = rand.nextInt(3) + 1;

            LinkedList<Integer> destino = null;
            LinkedList<Integer> origem1 = null;
            LinkedList<Integer> origem2 = null;

            if (sorteio == 1) {
                destino = pilha1;
                origem1 = pilha2;
                origem2 = pilha3;
            } else if (sorteio == 2) {
                destino = pilha2;
                origem1 = pilha1;
                origem2 = pilha3;
            } else {
                destino = pilha3;
                origem1 = pilha1;
                origem2 = pilha2;
            }

            if (origem1.isEmpty() || origem2.isEmpty()) {
                System.out.println("\nO programa foi encerrado porque uma das pilhas ficou vazia.");
                break;
            }

            int topo1 = origem1.pop();
            int topo2 = origem2.pop();

            System.out.println("Empilhando os números " + topo1 + " e " + topo2 + " na pilha " + sorteio);

            destino.push(topo1);
            destino.push(topo2);
        }

        System.out.println("\n=== PILHAS FINAIS ===");
        imprimirPilhas(pilha1, pilha2, pilha3);
    }

    public static void imprimirPilhas(LinkedList<Integer> p1, LinkedList<Integer> p2, LinkedList<Integer> p3) {
        System.out.println("Pilha 1: " + p1);
        System.out.println("Pilha 2: " + p2);
        System.out.println("Pilha 3: " + p3);
    }
}
