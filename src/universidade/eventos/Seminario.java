package universidade.eventos;

import java.time.LocalDate;

public class Seminario extends Evento {
    private String tema;

    public Seminario(String titulo, LocalDate data, Local local, Organizador organizador, int capacidade, String tema) {
        super(titulo, data, local, organizador, capacidade);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    @Override
    public String toString() {
        return "Seminário: " + super.toString() + " | tema=" + tema;
    }
}

