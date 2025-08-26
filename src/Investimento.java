import java.time.LocalDate;

public class Investimento {
    private String tipo;
    private double valor;
    private LocalDate dataAplicacao;

    public Investimento() {}

    public Investimento(String tipo, double valor, LocalDate dataAplicacao) {
        this.tipo = tipo;
        this.valor = valor;
        this.dataAplicacao = dataAplicacao;
    }

    public void registrarInvestimento() {
        System.out.println("Registrando investimento: " + tipo + " de R$" + valor);
    }

    public void listarInvestimentos() {
        System.out.println("Listando investimentos...");
    }
}
