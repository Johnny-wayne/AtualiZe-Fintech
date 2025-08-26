import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("João Silva", "joao@email.com", "123.456.789-00");
        usuario.cadastrarUsuario();

        Recebimento salario = new Recebimento(5000.0, LocalDate.now(), "Salário");
        salario.registrarRecebimento();

        Gasto mercado = new Gasto(200.0, LocalDate.now(), "Alimentação");
        mercado.registrarGasto();

        Investimento tesouro = new Investimento("Tesouro Direto", 1000.0, LocalDate.now());
        tesouro.registrarInvestimento();
    }
}
