package universidade.eventos;

import java.time.LocalDate;

public class Palestra extends Evento {
    private Instrutor instrutor;

    public Palestra(String titulo, LocalDate data, Local local, Organizador organizador, int capacidade, Instrutor instrutor) {
        super(titulo, data, local, organizador, capacidade);
        this.instrutor = instrutor;
    }

    public Instrutor getInstrutor() {
        return instrutor;
    }

    @Override
    public String toString() {
        return "Palestra: " + super.toString() + " | " + instrutor.toString();
    }
}

