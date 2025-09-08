public class Conta {
    private int id;
    private String banco;
    private String numero;
    private String tipo;
    private double saldo;

    public Conta() {}
    public Conta(String banco, String numero, String tipo, double saldo) {
        this.banco = banco;
        this.numero = numero;
        this.tipo = tipo;
        this.saldo = saldo;
    }
    public void setBanco(String banco) { this.banco = banco; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public void atualizarSaldo(double valor) {
        // Implementação
    }
    public java.util.List exibirExtrato() {
        // Implementação
        return null;
    }

    @Override
    public String toString() {
        return "Conta {Banco: " + banco + ", Número: " + numero + ", Tipo: " + tipo + ", Saldo: R$" + String.format("%.2f", saldo) + "}";
    }
}
