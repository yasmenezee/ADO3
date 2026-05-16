// ...existing code...
import java.util.Random;
import java.util.Scanner;

public class CampoMinado {

    static int[][] matriz;
    static int linhas;
    static int colunas;
    static int totalBombas;
    static int pontuacao = 0;
    static int maxPontuacao;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Configuração inicial ---
        System.out.println("=== CAMPO MINADO ===\n");

        linhas = lerIntMin(sc, "Informe o número de linhas (mínimo 2): ", 2);
        colunas = lerIntMin(sc, "Informe o número de colunas (mínimo 2): ", 2);

        int totalCelulas = linhas * colunas;

        do {
            totalBombas = lerInt(sc, "Informe a quantidade de bombas (entre 1 e " + (totalCelulas - 1) + "): ");
        } while (totalBombas <= 0 || totalBombas >= totalCelulas);

        maxPontuacao = totalCelulas - totalBombas;

        // --- Preparação do jogo ---
        matriz = new int[linhas][colunas];
        distribuirBombas();

        // --- Início do jogo ---
        boolean perdeu = false;

        while (pontuacao < maxPontuacao && !perdeu) {
            System.out.println("\nTabuleiro atual:");
            imprimirMatriz();
            System.out.println("Pontuação: " + pontuacao + " | Células restantes: " + (maxPontuacao - pontuacao));

            int linha, coluna;

            // Leitura da posição
            while (true) {
                linha = lerInt(sc, "\nEscolha a linha (0 a " + (linhas - 1) + "): ");
                coluna = lerInt(sc, "Escolha a coluna (0 a " + (colunas - 1) + "): ");

                if (linha < 0 || linha >= linhas || coluna < 0 || coluna >= colunas) {
                    System.out.println("Posição inválida! Tente novamente.");
                } else if (matriz[linha][coluna] != 0) { // permite escolher apenas células não reveladas (0)
                    System.out.println("Esta posição já foi marcada. Escolha outra.");
                } else {
                    break;
                }
            }

            if (matriz[linha][coluna] == -1) {
                // Bomba!
                matriz[linha][coluna] = -2; // marca como bomba revelada
                perdeu = true;
            } else {
                // Posição livre
                matriz[linha][coluna] = 1;
                pontuacao++;

                if (haiBombaAoRedor(linha, coluna)) {
                    System.out.println("⚠ Cuidado: bomba próxima!");
                }
            }
        }

        // --- Término do jogo ---
        System.out.println("\n=== FIM DE JOGO ===\n");
        System.out.println("Tabuleiro final:");
        imprimirMatrizFinal();
        System.out.println("\nPontuação: " + pontuacao);

        if (!perdeu && pontuacao == maxPontuacao) {
            System.out.println("\nParabéns, você ganhou o jogo! 🎉");
        } else {
            System.out.println("\nGame Over!");
        }

        sc.close();
    }

    // Leitura segura de inteiro
    static int lerInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int v = sc.nextInt();
                return v;
            } else {
                sc.next(); // descarta token inválido
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
            }
        }
    }

    static int lerIntMin(Scanner sc, String prompt, int minimo) {
        int v;
        do {
            v = lerInt(sc, prompt);
            if (v < minimo) {
                System.out.println("Valor mínimo é " + minimo + ". Tente novamente.");
            }
        } while (v < minimo);
        return v;
    }

    // Distribui bombas aleatoriamente na matriz
    static void distribuirBombas() {
        Random rand = new Random();
        int colocadas = 0;

        while (colocadas < totalBombas) {
            int i = rand.nextInt(linhas);
            int j = rand.nextInt(colunas);

            if (matriz[i][j] != -1) {
                matriz[i][j] = -1;
                colocadas++;
            }
        }
    }

    // Imprime a matriz com "_", "x" e "b" (durante o jogo)
    static void imprimirMatriz() {
        for (int i = 0; i < linhas; i++) {
            System.out.print("[ ");
            for (int j = 0; j < colunas; j++) {
                if (matriz[i][j] == 1) {
                    System.out.print("x ");
                } else if (matriz[i][j] == -2) {
                    System.out.print("b ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println("]");
        }
    }

    // Imprime o tabuleiro final revelando bombas não encontradas
    static void imprimirMatrizFinal() {
        for (int i = 0; i < linhas; i++) {
            System.out.print("[ ");
            for (int j = 0; j < colunas; j++) {
                if (matriz[i][j] == 1) {
                    System.out.print("x ");
                } else if (matriz[i][j] == -1 || matriz[i][j] == -2) {
                    System.out.print("b ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println("]");
        }
    }

    // Retorna true se há bomba ao redor da posição (i, j)
    static boolean haiBombaAoRedor(int i, int j) {
        for (int di = -1; di <= 1; di++) {
            for (int dj = -1; dj <= 1; dj++) {
                if (di == 0 && dj == 0) continue;

                int ni = i + di;
                int nj = j + dj;

                if (ni >= 0 && ni < linhas && nj >= 0 && nj < colunas) {
                    if (matriz[ni][nj] == -1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
