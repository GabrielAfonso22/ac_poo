package universidade.eventos;

public class Instrutor extends PessoaResponsavel {
    private String area;

    public Instrutor(String nome, String email, String area) {
        super(nome, email);
        this.area = area;
    }

    public String getArea() {
        return area;
    }

    @Override
    public String toString() {
        return String.format("Instrutor: %s, área=%s", super.toString(), area);
    }
}

