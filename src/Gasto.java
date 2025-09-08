import java.time.LocalDate;

public class Gasto {
    private double valor;
    private LocalDate data;
    private String categoria;

    public Gasto() {}

    public Gasto(double valor, LocalDate data, String categoria) {
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public void registrarGasto() {
        System.out.println("Registrando gasto de R$" + valor + " na categoria: " + categoria);
    }

    public void listarGastos() {
        System.out.println("Listando gastos...");
    }

    public double getValor() { return valor; }

    public void setValor(double valor) { this.valor = valor; }
    public void setData(java.time.LocalDate data) { this.data = data; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return "Gasto {Categoria: " + categoria + ", Valor: R$" + String.format("%.2f", valor) + ", Data: " + data + "}";
    }
}
