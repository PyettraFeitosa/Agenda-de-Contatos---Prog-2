import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- AGENDA DE CONTATOS ---");
            System.out.println("1. Adicionar contato");
            System.out.println("2. Remover contato");
            System.out.println("3. Buscar contato");
            System.out.println("4. Listar contatos por nome");
            System.out.println("5. Listar contatos por data");
            System.out.println("6. Agrupar por categoria");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.println("Categorias: AMIGOS, TRABALHO, FAMILIA, OUTROS");
                    System.out.print("Categoria: ");
                    Categoria categoria = Categoria.valueOf(scanner.nextLine().toUpperCase());

                    Contato contato = new Contato(nome, telefone, email, categoria);
                    agenda.adicionarContato(contato);
                    break;

                case 2:
                    System.out.print("Nome do contato a remover: ");
                    String nomeRemover = scanner.nextLine();
                    agenda.removerContato(nomeRemover);
                    break;

                case 3:
                    if (agenda.estaVazia()) {
                        System.out.println("Agenda vazia.");
                    } else {
                        System.out.print("Nome do contato a buscar: ");
                        String nomeBuscar = scanner.nextLine();
                        Contato encontrado = agenda.buscarContato(nomeBuscar);
                        if (encontrado != null) {
                            System.out.println(encontrado);
                        } else {
                            System.out.println("Contato não encontrado.");
                        }
                    }
                    break;

                case 4:
                    if (agenda.estaVazia()) {
                        System.out.println("Agenda vazia.");
                    } else {
                        List<Contato> ordenadosNome = agenda.listarContatosOrdenadosPorNome();
                        ordenadosNome.forEach(System.out::println);
                    }
                    break;

                case 5:
                    if (agenda.estaVazia()) {
                        System.out.println("Agenda vazia.");
                    } else {
                        List<Contato> ordenadosData = agenda.listarContatosOrdenadosPorData();
                        ordenadosData.forEach(System.out::println);
                    }
                    break;

                case 6:
                    if (agenda.estaVazia()) {
                        System.out.println("Agenda vazia.");
                    } else {
                        Map<Categoria, List<Contato>> agrupados = agenda.agruparPorCategoria();
                        for (Categoria cat : agrupados.keySet()) {
                            System.out.println("\nCategoria: " + cat);
                            agrupados.get(cat).forEach(System.out::println);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
