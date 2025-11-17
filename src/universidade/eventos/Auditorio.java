package universidade.eventos;

public class Auditorio extends Local {
    private boolean possuiPalco;

    public Auditorio(String nome, String endereco, int capacidade, boolean possuiPalco) {
        super(nome, endereco, capacidade);
        this.possuiPalco = possuiPalco;
    }

    public boolean isPossuiPalco() {
        return possuiPalco;
    }

    @Override
    public String toString() {
        return String.format("Auditório - %s, possuiPalco=%b", super.toString(), possuiPalco);
    }
}

