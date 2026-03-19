package nuevoproyectogitcarlos;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tablero tablero = new Tablero();
		 Pieza reyBlanco = new Pieza("Rey", "Blanco");
	        Pieza torreNegra = new Pieza("Torre", "Negro");
	        tablero.colocarPieza(4, 0, reyBlanco);
	        tablero.colocarPieza(0, 9, torreNegra);

	        tablero.mostrarTablero();
	}

}
