package universidade.eventos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Evento {
    private String titulo;
    private LocalDate data;
    private Local local;
    private Organizador organizador;
    private List<Participante> participantes = new ArrayList<>();
    private int capacidade;

    public Evento(String titulo, LocalDate data, Local local, Organizador organizador, int capacidade) {
        this.titulo = titulo;
        this.data = data;
        this.local = local;
        this.organizador = organizador;
        this.capacidade = capacidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getData() {
        return data;
    }

    public Local getLocal() {
        return local;
    }

    public Organizador getOrganizador() {
        return organizador;
    }

    public List<Participante> getParticipantes() {
        return participantes;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public boolean inscrever(Participante p) {
        if (participantes.size() < capacidade) {
            participantes.add(p);
            return true;
        }
        return false;
    }

    public boolean cancelarInscricao(Participante p) {
        return participantes.remove(p);
    }

    @Override
    public String toString() {
        return String.format("%s - %s | %s | cap=%d | inscritos=%d", titulo, data.toString(), local.toString(), capacidade, participantes.size());
    }
}

