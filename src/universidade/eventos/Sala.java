package universidade.eventos;

public class Sala extends Local {
    private int numero;

    public Sala(String nome, String endereco, int capacidade, int numero) {
        super(nome, endereco, capacidade);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return String.format("Sala %d - %s", numero, super.toString());
    }
}

