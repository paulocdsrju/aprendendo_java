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
            verificar("70\n1.75\n", "Seu IMC é: 22.86", "Peso normal");
            verificar("abc\n", "Erro:");
            verificar("70\n0\n", "Erro:");
            verificar("-1\n", "Erro:");
            verificar("NaN\n", "Erro:");
            verificar("Infinity\n", "Erro:");

            verificar("", "Erro: Informe um número válido.");
            verificar("70\n", "Erro: Informe um número válido.");
            verificar("1e300\n1e-300\n", "Resultado fora do intervalo numérico.");
            verificar("1e-300\n1e300\n", "Resultado fora do intervalo numérico.");

            Locale.setDefault(Locale.forLanguageTag("pt-BR"));
            verificar("70\n1,75\n", "Seu IMC é: 22,86", "Peso normal");
        } finally {
            System.setIn(entrada);
            System.setOut(saida);
            Locale.setDefault(locale);
        }
        System.out.println("11 testes de entrada aprovados.");
    }

    private static void verificar(String dados, String... esperados) throws Exception {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(dados.getBytes(StandardCharsets.UTF_8)));
        System.setOut(new PrintStream(buffer, true, "UTF-8"));
        CalculadoraIMC.main(new String[0]);
        String resultado = buffer.toString("UTF-8");
        for (String esperado : esperados) {
            if (!resultado.contains(esperado)) {
                throw new AssertionError("Entrada: " + dados + " Esperado: " + esperado);
            }
        }
    }
}
