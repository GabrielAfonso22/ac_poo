package universidade.eventos;

public class Laboratorio extends Local {
    private int numeroComputadores;

    public Laboratorio(String nome, String endereco, int capacidade, int numeroComputadores) {
        super(nome, endereco, capacidade);
        this.numeroComputadores = numeroComputadores;
    }

    public int getNumeroComputadores() {
        return numeroComputadores;
    }

    @Override
    public String toString() {
        return String.format("Laboratório - %s, computadores=%d", super.toString(), numeroComputadores);
    }
}

