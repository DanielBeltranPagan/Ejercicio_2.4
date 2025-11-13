import java.util.Scanner;

public class Multihilo {

    static class HiloBloques extends Thread {
        private int id;
        private int inicio;
        private int fin;

        public HiloBloques(int id, int inicio, int fin) {
            this.id = id;
            this.inicio = inicio;
            this.fin = fin;
        }

        @Override
        public void run() {
            for (int i = inicio; i < fin; i++) {
                System.out.println("Soy el hilo " + id + " digo el num " + i + " y el cuadrado es " + (i * i));
                try { Thread.sleep(50); } catch (InterruptedException e) { }
            }
        }
    }

    static class HiloCiclico extends Thread {
        private int id;
        private int N;
        private int M;

        public HiloCiclico(int id, int N, int M) {
            this.id = id;
            this.N = N;
            this.M = M;
        }

        @Override
        public void run() {
            for (int i = id; i < N; i += M) {
                System.out.println("Soy el hilo " + id + " digo el num " + i + " y el cuadrado es " + (i * i));
                try { Thread.sleep(50); } catch (InterruptedException e) { }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la cantidad total de trabajo (N): ");
        int N = sc.nextInt();

        System.out.print("Introduce el número de hilos (M): ");
        int M = sc.nextInt();

        System.out.println("\nCOMIENZA LA IMPLEMENTACIÓN POR BLOQUES");

        HiloBloques[] hilosBloques = new HiloBloques[M];
        int tamanoBase = N / M;
        int resto = N % M;
        int inicio = 0;

        for (int i = 0; i < M; i++) {
            int tamano = tamanoBase + (i < resto ? 1 : 0);
            int fin = inicio + tamano;
            if (inicio >= N) break;
            hilosBloques[i] = new HiloBloques(i, inicio, Math.min(fin, N));
            hilosBloques[i].start();
            inicio = fin;
        }

        for (int i = 0; i < M; i++) {
            try {
                if (hilosBloques[i] != null) hilosBloques[i].join();
            } catch (InterruptedException e) { }
        }

        System.out.println("\nCOMIENZA LA IMPLEMENTACIÓN CÍCLICA");

        HiloCiclico[] hilosCiclicos = new HiloCiclico[M];
        for (int i = 0; i < M; i++) {
            hilosCiclicos[i] = new HiloCiclico(i, N, M);
            hilosCiclicos[i].start();
        }

        for (int i = 0; i < M; i++) {
            try {
                hilosCiclicos[i].join();
            } catch (InterruptedException e) { }
        }

        System.out.println("\nFIN DEL PROGRAMA");
        sc.close();
    }
}
