import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException; // Importar para tratar erros de input

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Usuario usuario;
    private static List<Recebimento> recebimentos = new ArrayList<>();
    private static List<Gasto> gastos = new ArrayList<>();
    private static List<Investimento> investimentos = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("===== FINTECH - SISTEMA DE CONTROLE FINANCEIRO =====");
        cadastrarUsuario();

        int opcao;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Registrar Recebimento");
            System.out.println("2 - Registrar Gasto");
            System.out.println("3 - Gerenciar Investimentos"); // Nova opção
            System.out.println("4 - Exibir Resumo Financeiro");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro(); // Usar método auxiliar para ler int

            switch (opcao) {
                case 1 -> registrarRecebimento();
                case 2 -> registrarGasto();
                case 3 -> menuInvestimentos(); // Chama o novo menu de investimentos
                case 4 -> exibirResumo();
                case 0 -> System.out.println("Saindo... Obrigado por usar o Fintech!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        scanner.close(); // Fechar o scanner ao sair
    }

    // --- Métodos Auxiliares para Leitura de Input ---
    private static int lerInteiro() {
        while (true) {
            try {
                int valor = scanner.nextInt();
                scanner.nextLine(); // Limpar buffer
                return valor;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Por favor, digite um número inteiro: ");
                scanner.nextLine(); // Limpar a entrada inválida
            }
        }
    }

    private static double lerDouble() {
        while (true) {
            try {
                double valor = scanner.nextDouble();
                scanner.nextLine(); // Limpar buffer
                return valor;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Por favor, digite um número (ex: 100.50): ");
                scanner.nextLine(); // Limpar a entrada inválida
            }
        }
    }

    // --- Métodos de Cadastro e Exibição Existentes ---
    private static void cadastrarUsuario() {
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite seu email: ");
        String email = scanner.nextLine();
        System.out.print("Digite seu CPF: ");
        String cpf = scanner.nextLine();

        usuario = new Usuario(nome, email, cpf);
        usuario.cadastrarUsuario();
    }

    private static void registrarRecebimento() {
        System.out.print("Descrição do recebimento: ");
        String descricao = scanner.nextLine();
        System.out.print("Valor: ");
        double valor = lerDouble();

        Recebimento recebimento = new Recebimento(valor, LocalDate.now(), descricao);
        recebimento.registrarRecebimento();
        recebimentos.add(recebimento);
    }

    private static void registrarGasto() {
        System.out.print("Descrição do gasto: ");
        String descricao = scanner.nextLine();
        System.out.print("Valor: ");
        double valor = lerDouble();

        Gasto gasto = new Gasto(valor, LocalDate.now(), descricao);
        gasto.registrarGasto();
        gastos.add(gasto);
    }

    private static void exibirResumo() {
        System.out.println("\n===== RESUMO FINANCEIRO =====");
        double totalRecebimentos = recebimentos.stream().mapToDouble(Recebimento::getValor).sum();
        double totalGastos = gastos.stream().mapToDouble(Gasto::getValor).sum();
        double totalInvestimentos = investimentos.stream().mapToDouble(Investimento::getValor).sum();
        double saldo = totalRecebimentos - totalGastos;

        System.out.println("Total Recebimentos: R$ " + String.format("%.2f", totalRecebimentos));
        System.out.println("Total Gastos: R$ " + String.format("%.2f", totalGastos));
        System.out.println("Total Investido: R$ " + String.format("%.2f", totalInvestimentos));
        System.out.println("Saldo disponível: R$ " + String.format("%.2f", saldo));
    }

    // --- NOVOS MÉTODOS PARA O MENU DE INVESTIMENTOS ---

    private static void menuInvestimentos() {
        int opcaoInvestimento;
        do {
            System.out.println("\n===== ÁREA DE INVESTIMENTOS =====");
            System.out.println("1 - Cadastrar Novo Investimento");
            System.out.println("2 - Listar Todos os Investimentos");
            System.out.println("3 - Calcular Ganho Futuro de Investimento");
            System.out.println("4 - Atualizar Investimento");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcaoInvestimento = lerInteiro();

            switch (opcaoInvestimento) {
                case 1 -> cadastrarNovoInvestimento();
                case 2 -> listarTodosInvestimentos();
                case 3 -> calcularGanhoFuturoParaInvestimentoEspecifico();
                case 4 -> atualizarInvestimento();
                case 0 -> System.out.println("Voltando ao Menu Principal...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcaoInvestimento != 0);
    }

    private static void cadastrarNovoInvestimento() {
        System.out.print("Nome do investimento: ");
        String nome = scanner.nextLine();
        System.out.print("Tipo de investimento: ");
        String tipo = scanner.nextLine();
        System.out.print("Porcentagem de juros anual (ex: 5.0 para 5%): ");
        double jurosAoAno = lerDouble();
        System.out.print("Valor inicial: ");
        double valor = lerDouble();

        Investimento investimento = new Investimento(nome, tipo, valor, jurosAoAno, LocalDate.now());
        investimento.registrarInvestimento(); // Usa o método da classe Investimento para imprimir o registro
        investimentos.add(investimento);
        System.out.println("Investimento adicionado à lista.");
    }

    private static void listarTodosInvestimentos() {
        if (investimentos.isEmpty()) {
            System.out.println("Nenhum investimento cadastrado ainda.");
            return;
        }
        System.out.println("\n===== LISTA DE INVESTIMENTOS =====");
        for (int i = 0; i < investimentos.size(); i++) {
            System.out.println((i + 1) + ". " + investimentos.get(i).toString());
        }
        System.out.println("------------------------------------");
    }

    private static void calcularGanhoFuturoParaInvestimentoEspecifico() {
        if (investimentos.isEmpty()) {
            System.out.println("Nenhum investimento para calcular ganho. Cadastre um primeiro.");
            return;
        }

        listarTodosInvestimentos(); // Mostra os investimentos para o usuário escolher
        System.out.print("Digite o número do investimento para calcular o ganho futuro: ");
        int indice = lerInteiro() - 1; // Ajusta para índice de lista (0-based)

        if (indice >= 0 && indice < investimentos.size()) {
            Investimento investimentoSelecionado = investimentos.get(indice);
            System.out.print("Por quantos anos você quer calcular o ganho? ");
            int anos = lerInteiro();

            if (anos < 0) {
                System.out.println("O número de anos não pode ser negativo.");
                return;
            }

            double ganho = investimentoSelecionado.calcularGanhoFuturo(anos);
            double montanteFinal = investimentoSelecionado.calcularMontanteFuturo(anos);

            System.out.println("\n--- DETALHES DO CÁLCULO DE GANHO ---");
            System.out.println("Investimento: " + investimentoSelecionado.getNome());
            System.out.println("Valor Inicial: R$" + String.format("%.2f", investimentoSelecionado.getValor()));
            System.out.println("Juros Anuais: " + String.format("%.2f", investimentoSelecionado.getJurosAoAno()) + "%");
            System.out.println("Período de Cálculo: " + anos + " anos");
            System.out.println("Ganho Total Estimado: R$" + String.format("%.2f", ganho));
            System.out.println("Montante Final Estimado: R$" + String.format("%.2f", montanteFinal));
            System.out.println("------------------------------------");

        } else {
            System.out.println("Número de investimento inválido.");
        }
    }

    private static void atualizarInvestimento() {
        if (investimentos.isEmpty()) {
            System.out.println("Nenhum investimento para atualizar.");
            return;
        }

        listarTodosInvestimentos();
        System.out.print("Digite o número do investimento que deseja atualizar: ");
        int indice = lerInteiro() - 1;

        if (indice >= 0 && indice < investimentos.size()) {
            Investimento investimento = investimentos.get(indice);
            System.out.println("Você está atualizando: " + investimento.getNome());

            System.out.print("Novo nome (atual: " + investimento.getNome() + ", deixe em branco para manter): ");
            String novoNome = scanner.nextLine();
            if (!novoNome.isEmpty()) {
                investimento.setNome(novoNome);
            }

            System.out.print("Novo tipo (atual: " + investimento.getTipo() + ", deixe em branco para manter): ");
            String novoTipo = scanner.nextLine();
            if (!novoTipo.isEmpty()) {
                investimento.setTipo(novoTipo);
            }

            System.out.print("Nova porcentagem de juros anual (atual: " + String.format("%.2f", investimento.getJurosAoAno()) + "%, digite 0 para manter): ");
            double novosJuros = lerDouble();
            if (novosJuros != 0) { // Assumindo que 0 não é uma taxa de juros comum para atualização
                investimento.setJurosAoAno(novosJuros);
            }

            System.out.print("Novo valor inicial (atual: R$" + String.format("%.2f", investimento.getValor()) + ", digite 0 para manter): ");
            double novoValor = lerDouble();
            if (novoValor != 0) { // Assumindo que 0 não é um valor inicial comum para atualização
                investimento.setValor(novoValor);
            }

            // Não faz sentido mudar a data de aplicação em uma atualização, mas se fosse necessário:
            // investimento.setDataAplicacao(LocalDate.now());

            System.out.println("Investimento atualizado com sucesso!");
            System.out.println(investimento.toString());

        } else {
            System.out.println("Número de investimento inválido.");
        }
    }
}