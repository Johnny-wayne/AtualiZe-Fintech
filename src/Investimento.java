import java.time.LocalDate;
import java.time.format.DateTimeFormatter; // Importar para formatar a data

public class Investimento {
    private String nome;
    private String tipo;
    private double valor;
    private double jurosAoAno;
    private LocalDate dataAplicacao;

    public Investimento() {}

    public Investimento(String nome, String tipo, double valor, double jurosAoAno, LocalDate dataAplicacao) {
        this.nome = nome;
        this.tipo = tipo;
        this.valor = valor;
        this.jurosAoAno = jurosAoAno;
        this.dataAplicacao = dataAplicacao;
    }

    public void registrarInvestimento() {
        System.out.println("Registrando investimento: " + nome + " de R$" + String.format("%.2f", valor));
        System.out.println("Tipo: " + tipo + " | " + String.format("%.2f", jurosAoAno) + " a.a.");
        System.out.println("Aplicado: " + dataAplicacao);
    }

    /* Calcula o ganho futuro do investimento usando juros compostos. */
    public double calcularGanhoFuturo(int anos) {
        if (anos < 0) {
            // Não joga exceção aqui para evitar que o programa pare, mas avisa.
            // A validação principal deve ser feita antes de chamar este método, no Main.
            System.err.println("Erro: O número de anos não pode ser negativo no cálculo de ganho.");
            return 0.0;
        }
        if (valor <= 0) {
            return 0.0; // Não há ganho se o valor inicial for zero ou negativo
        }

        // Converte a taxa de juros anual percentual para decimal
        double taxaDecimal = jurosAoAno / 100.0;

        // Calcula o montante final usando a fórmula de juros compostos: M = C * (1 + i)^t
        double montanteFinal = valor * Math.pow((1 + taxaDecimal), anos);

        // O ganho é o montante final menos o valor inicial
        double ganho = montanteFinal - valor;

        // Removido System.out.println daqui para que o Main decida como exibir
        return ganho;
    }

    public double calcularMontanteFuturo(int anos) {
        if (anos < 0) {
            System.err.println("Erro: O número de anos não pode ser negativo no cálculo de montante.");
            return 0.0;
        }
        if (valor <= 0) {
            return 0.0;
        }
        double taxaDecimal = jurosAoAno / 100.0;
        return valor * Math.pow((1 + taxaDecimal), anos);
    }

    // --- Getters ---
    public double getValor() { return valor; }
    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
    public double getJurosAoAno() { return jurosAoAno; }
    public LocalDate getDataAplicacao() { return dataAplicacao; }

    // --- Setters (para a funcionalidade de atualizar) ---
    public void setNome(String nome) { this.nome = nome; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setValor(double valor) { this.valor = valor; }
    public void setJurosAoAno(double jurosAoAno) { this.jurosAoAno = jurosAoAno; }
    public void setDataAplicacao(LocalDate dataAplicacao) { this.dataAplicacao = dataAplicacao; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "  Nome: " + nome +
                " | Tipo: " + tipo +
                " | Valor: R$" + String.format("%.2f", valor) +
                " | Juros a.a.: " + String.format("%.2f", jurosAoAno) + "%" +
                " | Data Aplicação: " + dataAplicacao.format(formatter);
    }
}