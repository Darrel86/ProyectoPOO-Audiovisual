package uni1a;

import java.util.ArrayList;

public class StreamGaming extends ContenidoAudiovisual {

    private String plataforma;
    private ArrayList<Jugador> jugadores = new ArrayList<>();

    public StreamGaming(String titulo, int duracion, String genero, String plataforma) {
        super(titulo, duracion, genero);
        this.plataforma = plataforma;
    }

    public void agregarJugador(Jugador j) {
        jugadores.add(j);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Stream Gaming:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Plataforma: " + plataforma);

        for (Jugador j : jugadores) {
            j.mostrarInfo();
        }

        System.out.println();
    }
}