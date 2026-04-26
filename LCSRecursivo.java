public class LCSRecursivo {
    public int calcularComprimento(String a, String b, int i, int j) {
        // Caso base: uma das strings chegou ao fim
        if (i == 0 || j == 0) {
            return 0;
        }
        // Se os caracteres atuais são iguais, faz parte da LCS
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
            return 1 + calcularComprimento(a, b, i - 1, j - 1);
        }
        // Caso contrário, tenta as duas possibilidades e pega o maior
        return Math.max(
            calcularComprimento(a, b, i - 1, j),
            calcularComprimento(a, b, i, j - 1)
        );
    }
    public String reconstruir(String a, String b, int i, int j) {
        if (i == 0 || j == 0) {
            return "";
        }

        if (a.charAt(i - 1) == b.charAt(j - 1)) {
            return reconstruir(a, b, i - 1, j - 1) + a.charAt(i - 1);
        }

        if (calcularComprimento(a, b, i - 1, j) >= calcularComprimento(a, b, i, j - 1)) {
            return reconstruir(a, b, i - 1, j);
        } else {
            return reconstruir(a, b, i, j - 1);
        }
    }
    public void resolver(String a, String b) {
        int m = a.length();
        int n = b.length();

        System.out.println("=== ABORDAGEM RECURSIVA ===");
        System.out.println("String A: \"" + a + "\"");
        System.out.println("String B: \"" + b + "\"");

        long inicio = System.nanoTime();
        int comprimento = calcularComprimento(a, b, m, n);
        String subsequencia = reconstruir(a, b, m, n);
        long fim = System.nanoTime();

        System.out.println("Comprimento da LCS : " + comprimento);
        System.out.println("Subsequência       : \"" + subsequencia + "\"");
        System.out.printf("Tempo de execução  : %.4f ms%n", (fim - inicio) / 1_000_000.0);
        System.out.println("Complexidade       : O(2^n) — exponencial");
        System.out.println();
    }
}