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

    @Override
    public String toString() {
        return "Recebimento {Descrição: " + descricao + ", Valor: R$" + String.format("%.2f", valor) + ", Data: " + data + "}";
    }

    public double getValor() { return valor; }

    public void setValor(double valor) { this.valor = valor; }
    public void setData(java.time.LocalDate data) { this.data = data; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
