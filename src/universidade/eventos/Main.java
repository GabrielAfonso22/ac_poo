package universidade.eventos;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Criar locais
        Sala sala101 = new Sala("Bloco A", "Rua 1, 100", 30, 101);
        Auditorio aud = new Auditorio("Auditório Central", "Av. Principal, 500", 200, true);
        Laboratorio lab = new Laboratorio("Lab de Computação", "Rua 2, 50", 20, 15);

        // Pessoas
        Organizador org = new Organizador("Carlos Silva", "carlos@uni.edu", "Depto. de CS");
        Instrutor instr = new Instrutor("Dra. Maria", "maria@uni.edu", "IA");

        // Eventos
        Palestra p = new Palestra("Introdução à IA", LocalDate.now().plusDays(10), aud, org, 100, instr);
        Minicurso m = new Minicurso("Hands-on Java", LocalDate.now().plusDays(20), lab, org, 20, 8);
        Seminario s = new Seminario("Pesquisa em POO", LocalDate.now().plusDays(30), sala101, org, 30, "Design Patterns");

        // Participantes
        Participante pa1 = new Participante("Ana", "ana@example.com");
        Participante pa2 = new Participante("Bruno", "bruno@example.com");
        Participante pa3 = new Participante("Carla", "carla@example.com");

        System.out.println(p);
        System.out.println(m);
        System.out.println(s);

        System.out.println("\nInscrevendo participantes em Minicurso (capacidade 20):");
        System.out.println("Inscrever Ana: " + m.inscrever(pa1));
        System.out.println("Inscrever Bruno: " + m.inscrever(pa2));
        System.out.println("Inscrever Carla: " + m.inscrever(pa3));

        System.out.println("\nParticipantes do Minicurso:");
        for (Participante pt : m.getParticipantes()) {
            System.out.println(" - " + pt);
        }

        System.out.println("\nTentando exceder capacidade (cap=2 para teste):");
        Minicurso pequeno = new Minicurso("Mini Teste", LocalDate.now().plusDays(5), sala101, org, 2, 2);
        System.out.println("Inscrever Ana: " + pequeno.inscrever(pa1));
        System.out.println("Inscrever Bruno: " + pequeno.inscrever(pa2));
        System.out.println("Inscrever Carla: " + pequeno.inscrever(pa3));
        System.out.println("Inscritos no pequeno: " + pequeno.getParticipantes().size());
    }
}

