public class Usuario {
    private String nome;
    private String email;
    private String cpf;

    public Usuario() {}

    public Usuario(String nome, String email, String cpf) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
    }

    public void cadastrarUsuario() {
        System.out.println("Cadastrando usuário: " + nome);
    }

    public void atualizarUsuario() {
        System.out.println("Atualizando dados do usuário: " + nome);
    }

    public void visualizarPerfil() {
        System.out.println("Visualizando perfil do usuário: " + nome);
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getCpf() { return cpf; }
}
