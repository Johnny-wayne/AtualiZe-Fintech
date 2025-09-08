public class MetaFinanceira {
    private int id;
    private String descricao;
    private double valorObjetivo;
    private java.util.Date prazo;

    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setValorObjetivo(double valorObjetivo) { this.valorObjetivo = valorObjetivo; }
    public void setPrazo(java.util.Date prazo) { this.prazo = prazo; }

    public void acompanhar() {
        // Implementação
    }

    @Override
    public String toString() {
        return "MetaFinanceira {Descrição: " + descricao + ", Valor Objetivo: R$" + String.format("%.2f", valorObjetivo) + ", Prazo: " + prazo + "}";
    }
}
