import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class TesteAgendaContatos {
    public static void main(String[] args) {
        String resultado = executar("1\nJoão Pedro\n0004\n1\nMaria\n0002\n3\n JOAO \n0\n");
        verificar(resultado, "João Pedro | 0004");
        if (resultado.contains("Maria |")) {
            throw new AssertionError("Busca exibiu um contato que não correspondia ao nome.");
        }

        verificar(executar("3\n \n0\n"), "Informe um nome para buscar.");
        verificar(executar("3\nAlex\n0\n"), "Nenhum contato encontrado.");
        verificar(executar("1\nAna\n0090\n2\n0\n"), "Ana | 0090");
        verificar(executar("1\n \n0009\n2\n0\n"), "Nenhum contato cadastrado.");
        String varios = executar("1\nJoão Pedro\n0004\n1\nMaria\n0002\n1\nJoão Silva\n0006\n3\njoao\n0\n");
        verificar(varios, "João Pedro | 0004");
        verificar(varios, "João Silva | 0006");
        if (varios.contains("Maria |")) {
            throw new AssertionError("Busca com vários resultados exibiu um contato alheio.");
        }
        String incompleto = executar("1\nAna\n");
        verificar(incompleto, "Telefone:");
        if (incompleto.contains("Contato adicionado.")) {
            throw new AssertionError("Cadastro incompleto não deveria ser aceito.");
        }
        String semTelefone = executar("1\nAna\n  \n2\n0\n");
        verificar(semTelefone, "Nome e telefone não podem ficar em branco.");
        verificar(semTelefone, "Nenhum contato cadastrado.");
        String buscaComAcento = executar("1\n JOAO SILVA \n 0007 \n3\n jOãO \n0\n");
        verificar(buscaComAcento, "JOAO SILVA | 0007");
        System.out.println("9 fluxos da agenda aprovados.");
    }

    private static String executar(String entrada) {
        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));
            System.setOut(captura);
            AgendaContatos.main(new String[0]);
        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    private static void verificar(String saida, String esperada) {
        if (!saida.contains(esperada)) {
            throw new AssertionError("Saída esperada não encontrada: " + esperada);
        }
    }
}
