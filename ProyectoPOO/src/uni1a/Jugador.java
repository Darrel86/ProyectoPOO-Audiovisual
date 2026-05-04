package uni1a;

public class Jugador {
    private String nombre;
    private String juego;

    public Jugador(String nombre, String juego) {
        this.nombre = nombre;
        this.juego = juego;
    }

    public void mostrarInfo() {
        System.out.println("Jugador: " + nombre + " | Juego: " + juego);
    }
}
