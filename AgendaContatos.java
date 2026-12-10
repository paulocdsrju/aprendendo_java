import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class AgendaContatos {
    private static class Contato {
        final String nome;
        final String telefone;

        Contato(String nome, String telefone) {
            this.nome = nome;
            this.telefone = telefone;
        }
    }

    public static void main(String[] args) {
        List<Contato> contatos = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Agenda de contatos");
            while (true) {
                System.out.println("1 - Adicionar | 2 - Listar | 3 - Buscar por nome | 0 - Sair");
                if (!scanner.hasNextLine()) return;

                String opcao = scanner.nextLine().trim();
                switch (opcao) {
                    case "1":
                        System.out.print("Nome: ");
                        if (!scanner.hasNextLine()) return;
                        String nome = scanner.nextLine().trim();
                        System.out.print("Telefone: ");
                        if (!scanner.hasNextLine()) return;
                        String telefone = scanner.nextLine().trim();

                        if (nome.isEmpty() || telefone.isEmpty()) {
                            System.out.println("Nome e telefone não podem ficar em branco.");
                        } else {
                            contatos.add(new Contato(nome, telefone));
                            System.out.println("Contato adicionado.");
                        }
                        break;
                    case "2":
                        if (contatos.isEmpty()) {
                            System.out.println("Nenhum contato cadastrado.");
                        } else {
                            for (Contato contato : contatos) {
                                System.out.println(contato.nome + " | " + contato.telefone);
                            }
                        }
                        break;
                    case "3":
                        System.out.print("Parte do nome: ");
                        if (!scanner.hasNextLine()) return;
                        String busca = chave(scanner.nextLine());
                        if (busca.isEmpty()) {
                            System.out.println("Informe um nome para buscar.");
                            break;
                        }
                        boolean encontrado = false;
                        for (Contato contato : contatos) {
                            if (chave(contato.nome).contains(busca)) {
                                System.out.println(contato.nome + " | " + contato.telefone);
                                encontrado = true;
                            }
                        }
                        if (!encontrado) System.out.println("Nenhum contato encontrado.");
                        break;
                    case "0":
                        System.out.println("Até logo!");
                        return;
                    default:
                        System.out.println("Opção inválida.");
                }
            }
        }
    }

    private static String chave(String texto) {
        String normalizado = Normalizer.normalize(texto.trim(), Normalizer.Form.NFD);
        return normalizado.replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT);
    }
}
