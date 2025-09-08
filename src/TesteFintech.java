public class TesteFintech {
    public static void main(String[] args) {
        // Testando herança: Recebimento e Gasto herdam de Transacao
        Recebimento receb = new Recebimento();
        receb.setValor(1000.0);
        receb.setData(java.time.LocalDate.of(2025, 9, 8));
        receb.setDescricao("Salário");
        System.out.println(receb);

        Gasto gasto = new Gasto();
        gasto.setValor(250.0);
        gasto.setData(java.time.LocalDate.of(2025, 9, 8));
        gasto.setCategoria("Supermercado");
        System.out.println(gasto);

        // Testando LogAuditoria
        LogAuditoria log = new LogAuditoria("Cadastro de Gasto", new java.util.Date(), "Johnny");
        log.registrarLog();
        System.out.println(log);
    }
}
