public class LCSDinamico {
    private int[][] tabela; // tabela de memorização (DP)

    public int calcularComprimento(String a, String b) {
        int m = a.length();
        int n = b.length();
        tabela = new int[m + 1][n + 1];

        // Preenche a tabela linha por linha
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    tabela[i][j] = 1 + tabela[i - 1][j - 1];
                } else {
                    tabela[i][j] = Math.max(tabela[i - 1][j], tabela[i][j - 1]);
                }
            }
        }

        return tabela[m][n];
    }
    public String reconstruir(String a, String b) {
        int i = a.length();
        int j = b.length();
        StringBuilder sb = new StringBuilder();

        while (i > 0 && j > 0) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                sb.append(a.charAt(i - 1));
                i--;
                j--;
            } else if (tabela[i - 1][j] >= tabela[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return sb.reverse().toString();
    }
    public void imprimirTabela(String a, String b) {
        System.out.println("  Tabela DP:");
        System.out.print("      ");
        for (char c : b.toCharArray()) {
            System.out.printf("%3c", c);
        }
        System.out.println();

        for (int i = 0; i <= a.length(); i++) {
            if (i == 0) {
                System.out.print("   ");
            } else {
                System.out.printf("%2c ", a.charAt(i - 1));
            }
            for (int j = 0; j <= b.length(); j++) {
                System.out.printf("%3d", tabela[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
    public void resolver(String a, String b) {
        System.out.println("=== ABORDAGEM COM PROGRAMAÇÃO DINÂMICA ===");
        System.out.println("String A: \"" + a + "\"");
        System.out.println("String B: \"" + b + "\"");

        long inicio = System.nanoTime();
        int comprimento = calcularComprimento(a, b);
        String subsequencia = reconstruir(a, b);
        long fim = System.nanoTime();

        System.out.println("Comprimento da LCS : " + comprimento);
        System.out.println("Subsequência       : \"" + subsequencia + "\"");
        System.out.printf("Tempo de execução  : %.4f ms%n", (fim - inicio) / 1_000_000.0);
        System.out.println("Complexidade       : O(m*n) — polinomial");
        System.out.println();

        imprimirTabela(a, b);
    }
}