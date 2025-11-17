package universidade.eventos;

import java.time.LocalDate;

public class Minicurso extends Evento {
    private int duracaoHoras;

    public Minicurso(String titulo, LocalDate data, Local local, Organizador organizador, int capacidade, int duracaoHoras) {
        super(titulo, data, local, organizador, capacidade);
        this.duracaoHoras = duracaoHoras;
    }

    public int getDuracaoHoras() {
        return duracaoHoras;
    }

    @Override
    public String toString() {
        return "Minicurso: " + super.toString() + " | duracao=" + duracaoHoras + "h";
    }
}

