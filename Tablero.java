package nuevoproyectogitcarlos;

public class Tablero {
	private Pieza[][] tablero;

    public Tablero() {
        tablero = new Pieza[8][8];
    }
    public void colocarPieza(int fila, int columna, Pieza pieza) {
        tablero[fila][columna] = pieza;
    }
    public void mostrarTablero() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (tablero[i][j] == null) {
                    System.out.print("[ ] ");
                } else {
                    System.out.print("[X] ");
                }
            }
            System.out.println();
        }
}
    }


