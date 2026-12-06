import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class TesteEntradaIMC {
    public static void main(String[] args) throws Exception {
        InputStream entrada = System.in;
        PrintStream saida = System.out;
        Locale locale = Locale.getDefault();
        try {
            Locale.setDefault(Locale.US);
            verificar("70\n1.75\n", "Peso normal");
            verificar("abc\n", "Erro:");
            verificar("70\n0\n", "Erro:");
            verificar("-1\n", "Erro:");
            verificar("NaN\n", "Erro:");
            verificar("Infinity\n", "Erro:");
        } finally {
            System.setIn(entrada);
            System.setOut(saida);
            Locale.setDefault(locale);
        }
        System.out.println("6 testes de entrada aprovados.");
    }

    private static void verificar(String dados, String esperado) throws Exception {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(dados.getBytes(StandardCharsets.UTF_8)));
        System.setOut(new PrintStream(buffer, true, "UTF-8"));
        CalculadoraIMC.main(new String[0]);
        if (!buffer.toString("UTF-8").contains(esperado)) {
            throw new AssertionError("Entrada: " + dados + " Esperado: " + esperado);
        }
    }
}
