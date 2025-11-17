package universidade.eventos;

public class Organizador extends PessoaResponsavel {
    private String departamento;

    public Organizador(String nome, String email, String departamento) {
        super(nome, email);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public String toString() {
        return String.format("Organizador: %s, depto=%s", super.toString(), departamento);
    }
}

