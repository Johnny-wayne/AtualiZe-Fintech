import java.time.LocalDate;

public class Recebimento {
    private double valor;
    private LocalDate data;
    private String descricao;

    public Recebimento() {}

    public Recebimento(double valor, LocalDate data, String descricao) {
        this.valor = valor;
        this.data = data;
        this.descricao = descricao;
    }

    public void registrarRecebimento() {
        System.out.println("Registrando recebimento: R$" + valor + " em " + data);
    }

    public void listarRecebimentos() {
        System.out.println("Listando recebimentos...");
    }

    public double getValor() { return valor; }
}
