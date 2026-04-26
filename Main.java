public class Main {

    public static void main(String[] args) {
        LCSRecursivo recursivo = new LCSRecursivo();
        LCSDinamico dinamico = new LCSDinamico();

        System.out.println("LONGEST COMMON SUBSEQUENCE (LCS)");
        System.out.println("EXEMPLO 1 — Caso tradicional");
        String a1 = "ABCBDAB";
        String b1 = "BDCABA";
        recursivo.resolver(a1, b1);
        dinamico.resolver(a1, b1);

        System.out.println("EXEMPLO 2 — Strings iguais");
        String a2 = "AGCAT";
        String b2 = "AGCAT";
        recursivo.resolver(a2, b2);
        dinamico.resolver(a2, b2);

        System.out.println("EXEMPLO 3 — Sem caracteres em comum");
        String a3 = "ABC";
        String b3 = "XYZ";
        recursivo.resolver(a3, b3);
        dinamico.resolver(a3, b3);

        System.out.println(" EXEMPLO 4 — Uma é subsequência da outra");
        String a4 = "AXBYCZ";
        String b4 = "ABC";
        recursivo.resolver(a4, b4);
        dinamico.resolver(a4, b4);
    }
}