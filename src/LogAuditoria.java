public class LogAuditoria {
    private int id;
    private String acao;
    private java.util.Date dataHora;
    private String usuario;

    public LogAuditoria() {}
    public LogAuditoria(String acao, java.util.Date dataHora, String usuario) {
        this.acao = acao;
        this.dataHora = dataHora;
        this.usuario = usuario;
    }

    public void registrarLog() {
        System.out.println("[AUDITORIA] Usuário: " + usuario + " | Ação: " + acao + " | Data/Hora: " + dataHora);
    }

    public void setAcao(String acao) { this.acao = acao; }
    public void setDataHora(java.util.Date dataHora) { this.dataHora = dataHora; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    @Override
    public String toString() {
        return "LogAuditoria {Usuário: " + usuario + ", Ação: " + acao + ", Data/Hora: " + dataHora + "}";
    }
}
