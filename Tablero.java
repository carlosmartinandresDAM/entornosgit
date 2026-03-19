package nuevoproyectogitcarlos;

public class Tablero {
	private Pieza[][] tablero;

    public Tablero() {
        tablero = new Pieza[8][8];
    }
    public void colocarPieza(int fila, int columna, Pieza pieza) {
        tablero[fila][columna] = pieza;
    }
}


