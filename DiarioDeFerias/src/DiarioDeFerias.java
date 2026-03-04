import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class DiarioDeFerias {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MeuDiarioDeFerias diario = new MeuDiarioDeFerias();
        int opcao = 0;

        while (opcao != 5) {

            System.out.println("\n===== DIÁRIO DE FÉRIAS =====");
            System.out.println("1 - Adicionar atividade");
            System.out.println("2 - Listar todas as atividades");
            System.out.println("3 - Pesquisar atividades por tag");
            System.out.println("4 - Listar atividades ordenadas por nota");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {

                    case 1:
                        System.out.print("Descrição: ");
                        String descricao = scanner.nextLine();

                        System.out.print("Nota (0 a 10): ");
                        double nota = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.print("Tag: ");
                        String tag = scanner.nextLine();

                        AtividadeDeFerias atividade =
                                new AtividadeDeFerias(descricao, nota, tag);

                        diario.adicionarAtividade(atividade);
                        System.out.println("Atividade adicionada com sucesso!");
                        break;

                    case 2:
                        List<AtividadeDeFerias> todas = diario.listarAtividades();
                        for (AtividadeDeFerias a : todas) {
                            System.out.println(a);
                        }
                        break;

                    case 3:
                        System.out.print("Digite a tag: ");
                        String tagBusca = scanner.nextLine();

                        List<AtividadeDeFerias> filtradas =
                                diario.pesquisarPorTag(tagBusca);

                        for (AtividadeDeFerias a : filtradas) {
                            System.out.println(a);
                        }
                        break;

                    case 4:
                        List<AtividadeDeFerias> ordenadas =
                                diario.listarOrdenadoPorNota();

                        for (AtividadeDeFerias a : ordenadas) {
                            System.out.println(a);
                        }
                        break;

                    case 5:
                        System.out.println("Saindo do programa...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número válido.");
                scanner.nextLine();
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        scanner.close();
    }
}