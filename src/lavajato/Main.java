package lavajato;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String ARQUIVO = "lavagens.txt";

    public static void main(String[] args) {
        OperacoesLavaJato sistema = new LavaJatoMoto();
        Scanner sc = new Scanner(System.in);

        try {
            sistema.carregarDados(ARQUIVO);
            System.out.println("Dados carregados de " + ARQUIVO);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
        }

        int opcao;
        do {
            System.out.println("\n===== LAVA JATO DE MOTO =====");
            System.out.println("1 - Cadastrar lavagem");
            System.out.println("2 - Pesquisar por placa");
            System.out.println("3 - Pesquisar por proprietário");
            System.out.println("4 - Remover lavagem");
            System.out.println("5 - Listar todas");
            System.out.println("6 - Total arrecadado");
            System.out.println("7 - Salvar dados");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            try {
                opcao = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1 -> {
                    try { // Req. 3: tratamento da exceção
                        System.out.print("Placa: ");
                        String placa = sc.nextLine();
                        System.out.print("Proprietário: ");
                        String dono = sc.nextLine();
                        System.out.print("Modelo da moto: ");
                        String modelo = sc.nextLine();
                        System.out.print("Tipo (simples/completa/polimento): ");
                        String tipo = sc.nextLine();
                        System.out.print("Preço (ex: 25.50): ");
                        double preco = Double.parseDouble(sc.nextLine().replace(",", "."));
                        sistema.cadastrar(new Lavagem(placa, dono, modelo, tipo, preco));
                        System.out.println("Lavagem cadastrada!");
                    } catch (LavagemException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: preço inválido.");
                    }
                }
                case 2 -> {
                    try {
                        System.out.print("Placa: ");
                        System.out.println(sistema.pesquisarPorPlaca(sc.nextLine()));
                    } catch (LavagemException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                }
                case 3 -> {
                    System.out.print("Nome (ou parte): ");
                    List<Lavagem> r = sistema.pesquisarPorProprietario(sc.nextLine());
                    if (r.isEmpty()) System.out.println("Nenhum resultado.");
                    else r.forEach(System.out::println);
                }
                case 4 -> {
                    try {
                        System.out.print("Placa a remover: ");
                        sistema.remover(sc.nextLine());
                        System.out.println("Removida com sucesso!");
                    } catch (LavagemException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                }
                case 5 -> {
                    List<Lavagem> todas = sistema.listarTodas();
                    if (todas.isEmpty()) System.out.println("Nenhuma lavagem cadastrada.");
                    else todas.forEach(System.out::println);
                }
                case 6 -> System.out.printf("Total arrecadado: R$ %.2f%n", sistema.calcularTotal());
                case 7 -> salvar(sistema);
                case 0 -> {
                    salvar(sistema);
                    System.out.println("Até logo!");
                }
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        sc.close();
    }

    private static void salvar(OperacoesLavaJato sistema) {
        try {
            sistema.salvarDados(ARQUIVO);
            System.out.println("Dados salvos em " + ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }
}
