/**
 * Trabalho de Estruturas de Dados 2 - Unipe - Centro Universitario de Joao Pessoa
 * Professor: Edkallenn (Ed)
 * Tema 3: Complexidade de Algoritmos (Notacao Big-O, Melhor/Medio/Pior Caso e Analise Assintotica)
 * Dupla: Luiz Gabriel e Matheus Pereira
 *
 * Como compilar e executar:
 *   javac ComplexidadeDemo.java
 *   java ComplexidadeDemo
 */
public class ComplexidadeDemo {

    // Classe auxiliar simples para devolver o indice encontrado + a quantidade de operacoes realizadas
    static class Resultado {
        int indice;
        long operacoes;

        Resultado(int indice, long operacoes) {
            this.indice = indice;
            this.operacoes = operacoes;
        }
    }

    /**
     * 1) O(1) - Complexidade Constante
     * Acessa diretamente uma posicao do vetor pelo indice.
     * Independente de o vetor ter 10 ou 1 milhao de elementos, realiza apenas 1 acesso.
     */
    public static Resultado acessoDireto(int[] vetor, int indice) {
        // Caso de borda: garante que o vetor existe e o indice esta dentro dos limites
        if (vetor == null || indice < 0 || indice >= vetor.length) {
            return new Resultado(-1, 1);
        }
        return new Resultado(vetor[indice], 1); // Sempre 1 unico acesso a memoria
    }

    /**
     * 2) O(n) - Complexidade Linear
     * Percorre o vetor elemento por elemento ate encontrar o alvo (ou chegar ao final).
     * - Melhor caso: O(1) -> alvo na primeira posicao (1 comparacao)
     * - Caso medio:  O(n) -> alvo no meio (~n/2 comparacoes)
     * - Pior caso:   O(n) -> alvo na ultima posicao ou inexistente (n comparacoes)
     */
    public static Resultado buscaLinear(int[] vetor, int alvo) {
        if (vetor == null) {
            return new Resultado(-1, 1);
        }
        long ops = 0;
        for (int i = 0; i < vetor.length; i++) {
            ops++;
            if (vetor[i] == alvo) {
                return new Resultado(i, ops); // Encontrou: interrompe imediatamente
            }
        }
        return new Resultado(-1, ops); // Nao encontrou apos percorrer todo o vetor
    }

    /**
     * 3) O(log n) - Complexidade Logaritmica
     * Pre-requisito obrigatorio: o vetor precisa estar ORDENADO.
     * A cada passo compara o elemento do meio e descarta metade do espaco de busca.
     */
    public static Resultado buscaBinaria(int[] vetorOrdenado, int alvo) {
        if (vetorOrdenado == null) {
            return new Resultado(-1, 1);
        }
        int inicio = 0;
        int fim = vetorOrdenado.length - 1;
        long ops = 0;

        while (inicio <= fim) {
            ops++;
            // Calcula o meio evitando possivel overflow de inteiros em vetores muito grandes
            int meio = inicio + (fim - inicio) / 2;

            if (vetorOrdenado[meio] == alvo) {
                return new Resultado(meio, ops);
            } else if (vetorOrdenado[meio] < alvo) {
                inicio = meio + 1; // Descarta toda a metade esquerda
            } else {
                fim = meio - 1;    // Descarta toda a metade direita
            }
        }
        return new Resultado(-1, ops);
    }

    /**
     * 4) O(n^2) - Complexidade Quadratica
     * Verifica se existem elementos duplicados comparando todos os pares possiveis (laco aninhado).
     * No pior caso (sem nenhum elemento repetido), faz n * (n - 1) / 2 comparacoes -> O(n^2).
     */
    public static Resultado temDuplicado(int[] vetor) {
        if (vetor == null) {
            return new Resultado(0, 1);
        }
        long ops = 0;
        for (int i = 0; i < vetor.length; i++) {
            for (int j = i + 1; j < vetor.length; j++) {
                ops++;
                if (vetor[i] == vetor[j]) {
                    return new Resultado(1, ops); // Duplicado encontrado
                }
            }
        }
        return new Resultado(0, ops); // Nenhum duplicado encontrado (pior caso)
    }

    // Metodo auxiliar: gera vetor ordenado [0, 1, 2, ..., n - 1] sem valores repetidos
    private static int[] gerarVetorOrdenado(int n) {
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            v[i] = i;
        }
        return v;
    }

    public static void main(String[] args) {
        // =========================================================================
        // TESTE 1: Demonstracao de Melhor Caso, Caso Medio e Pior Caso (Busca Linear)
        // =========================================================================
        System.out.println("=== TESTE 1: MELHOR, MEDIO E PIOR CASO (Busca Linear, n = 10.000) ===");
        int[] v10k = gerarVetorOrdenado(10_000);
        System.out.println("Melhor caso (alvo = 0):       " + buscaLinear(v10k, 0).operacoes + " operacao(oes)");
        System.out.println("Caso medio  (alvo = 4.999):   " + buscaLinear(v10k, 4_999).operacoes + " operacoes");
        System.out.println("Pior caso   (alvo = 10.000):  " + buscaLinear(v10k, 10_000).operacoes + " operacoes\n");

        // =========================================================================
        // TESTE 2: Batalha O(n) vs O(log n) com 1 milhao de elementos (Pior Caso)
        // =========================================================================
        System.out.println("=== TESTE 2: BUSCA LINEAR O(n) vs BUSCA BINARIA O(log n) (n = 1.000.000) ===");
        int[] v1M = gerarVetorOrdenado(1_000_000);

        long t1 = System.nanoTime();
        Resultado rLin = buscaLinear(v1M, 1_000_000);
        double msLin = (System.nanoTime() - t1) / 1_000_000.0;

        long t2 = System.nanoTime();
        Resultado rBin = buscaBinaria(v1M, 1_000_000);
        double msBin = (System.nanoTime() - t2) / 1_000_000.0;

        System.out.printf("Busca Linear  -> %,10d comparacoes | %.4f ms%n", rLin.operacoes, msLin);
        System.out.printf("Busca Binaria -> %,10d comparacoes | %.4f ms%n%n", rBin.operacoes, msBin);

        // =========================================================================
        // TESTE 3: Crescimento Assintotico Real comparando O(1), O(log n), O(n) e O(n^2)
        // =========================================================================
        System.out.println("=== TESTE 3: CRESCIMENTO ASSINTOTICO REAL (Pior Caso) ===");
        int[] tamanhos = {1_000, 10_000, 30_000};

        System.out.printf("%-8s | %-6s | %-8s | %-10s | %-15s | %-12s%n",
                "n", "O(1)", "O(log n)", "O(n)", "O(n^2) ops", "Tempo O(n^2)");
        System.out.println("------------------------------------------------------------------------");

        for (int n : tamanhos) {
            int[] v = gerarVetorOrdenado(n);

            long ops1 = acessoDireto(v, n / 2).operacoes;
            long opsLog = buscaBinaria(v, n).operacoes;
            long opsN = buscaLinear(v, n).operacoes;

            long ini = System.nanoTime();
            long opsN2 = temDuplicado(v).operacoes;
            double msN2 = (System.nanoTime() - ini) / 1_000_000.0;

            System.out.printf("%-8d | %-6d | %-8d | %-10d | %-15d | %.2f ms%n",
                    n, ops1, opsLog, opsN, opsN2, msN2);
        }
    }
}
