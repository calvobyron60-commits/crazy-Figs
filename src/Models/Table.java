/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.util.ArrayList;

/**
 *
 * @author byron
 */
public class Table {

    //cantidad maxima de letras del nombre del jugador que se muestran dentro
    //de cada casilla al imprimir la matriz en la terminal
    private static final int LARGO_NOMBRE = 8;

    //ancho en caracteres de cada casilla impresa, para que las columnas
    //queden alineadas aunque el texto incluya el nombre del jugador
    private static final int ANCHO_CASILLA = 25;

    private ArrayList<Piece> pieces = new ArrayList<Piece>();

    public Table() {
    }

    

    // Cambios matriz de fichas [se cambia el tipo de la matriz oculta de int[][] a Piece[][] para guardar la ficha real en cada casilla]
    private Piece[][] casillas = new Piece[4][4];

    public Piece[][] getCasillas() {
        return casillas;
    }

    public ArrayList<Piece> getPieces() {
        return pieces;
    }

    public void setPieces(ArrayList<Piece> pieces) {
        this.pieces = pieces;
    }

    // === INICIO CODIGO AGREGADO =====================
    // Matriz interna (oculta) de 4x4 que respalda el tablero visual.
    // No se muestra directamente al usuario, se usa solo para la logica del
    // juego (guardar que jugador ocupo cada casilla para poder revisarla
    // luego, por ejemplo al verificar ganador o empate).
    // null = casilla vacia, cualquier Piece = ficha que quedo colocada ahi.
    /**
     * Coloca en la matriz oculta la ficha que ocupa una casilla especifica.
     *
     * @param fila fila de la matriz (0 a 3)
     * @param columna columna de la matriz (0 a 3)
     * @param ficha ficha colocada
     * @return true si se pudo colocar, false si la casilla ya estaba ocupada
     * o si la posicion no es valida
     */
    public boolean colocarFicha(int fila, int columna, Piece ficha) {
        if (fila < 0 || fila > 3 || columna < 0 || columna > 3) {
            return false;
        }

        if (casillas[fila][columna] != null) {
            //la casilla ya fue ocupada anteriormente, no se sobreescribe
            return false;
        }

        casillas[fila][columna] = ficha;
        return true;
    }

    /**
     * Devuelve la ficha guardada en la matriz oculta para una casilla.
     *
     * @param fila fila de la matriz (0 a 3)
     * @param columna columna de la matriz (0 a 3)
     * @return null si la casilla esta vacia, o la ficha guardada
     */
    public Piece obtenerFicha(int fila, int columna) {
        if (fila < 0 || fila > 3 || columna < 0 || columna > 3) {
            return null;
        }
        return casillas[fila][columna];
    }

    /**
     * Indica si las 16 casillas de la matriz oculta ya fueron ocupadas.
     * Util para detectar mas adelante el empate.
     *
     * @return true si no quedan casillas vacias
     */
    public boolean estaCompleta() {
        for (Piece[] filaCasillas : casillas) {
            for (Piece valor : filaCasillas) {
                if (valor == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Vacia las 16 casillas de la matriz oculta y deja las fichas del mazo como
     * no usadas, para poder empezar una partida nueva sobre el mismo tablero.
     */
    public void limpiarCasillas() {

        for (int fila = 0; fila < 4; fila++) {
            for (int columna = 0; columna < 4; columna++) {
                casillas[fila][columna] = null;
            }
        }

        //las fichas vuelven a estar disponibles para elegirse
        for (Piece ficha : pieces) {
            ficha.setUsada(false);
            ficha.setPlayerPlaced(null);
        }
    }

    /**
     * Imprime en la terminal el contenido actual de la matriz oculta, con sus
     * filas y columnas. Sirve para comprobar que cada ficha se guarda en la
     * posicion correcta cada vez que se coloca una en el tablero.
     *
     * Es un metodo de apoyo para pruebas, no forma parte de la interfaz
     * grafica del juego.
     */
    public void mostrarMatriz() {

        System.out.println();
        System.out.println("=================== MATRIZ OCULTA 4x4 ===================");
        System.out.println("Leyenda: Tamano-Color-Forma-Agujero-Jugador");
        System.out.println("         Gr/Pe  Cy/Na  Cu/Ci  cA/sA   nombre j1 o j2");
        System.out.println();

        //encabezado con el numero de cada columna
        System.out.print("        ");
        for (int columna = 0; columna < 4; columna++) {
            System.out.printf("%-" + ANCHO_CASILLA + "s", "Col " + columna);
        }
        System.out.println();

        //una linea por cada fila de la matriz
        for (int fila = 0; fila < 4; fila++) {
            System.out.printf("Fila %d  ", fila);

            for (int columna = 0; columna < 4; columna++) {
                System.out.printf("%-" + ANCHO_CASILLA + "s", nombreCorto(casillas[fila][columna]));
            }

            System.out.println();
        }

        System.out.println("=========================================================");
        System.out.println();
    }

    /**
     * Arma un nombre corto de una ficha para poder mostrarla dentro de la
     * matriz sin ocupar demasiado espacio en la terminal.
     *
     * @param ficha ficha a describir, puede ser null
     * @return las iniciales de las cuatro caracteristicas, o "[vacia]" si la
     * casilla no tiene ficha
     */
    private String nombreCorto(Piece ficha) {

        if (ficha == null) {
            return "[vacia]";
        }

        //las dos primeras letras alcanzan para distinguir cada caracteristica
        //Grande/Pequeno -> Gr/Pe    Cyan/Naranja -> Cy/Na    Cuadrado/Circulo -> Cu/Ci
        String abrevSize = ficha.getSize().substring(0, 2);
        String abrevColor = ficha.getColor().substring(0, 2);
        String abrevForma = ficha.getForma().substring(0, 2);
        String abrevAgujero;

        if (ficha.isAgujero()) {
            abrevAgujero = "cA";//con agujero
        } else {
            abrevAgujero = "sA";//sin agujero
        }

        String caracteristicas = abrevSize + "-" + abrevColor + "-" + abrevForma
                + "-" + abrevAgujero;

        //si la ficha todavia no tiene jugador asignado se muestran solo las
        //caracteristicas, para no provocar un error de referencia nula
        if (ficha.getPlayerPlaced() == null) {
            return caracteristicas;
        }

        //se recorta el nombre solo si es mas largo que el maximo permitido.
        //Usar substring directamente romperia el programa con nombres cortos
        //como "Al" (StringIndexOutOfBoundsException).
        String nombreJugador = ficha.getPlayerPlaced().getName();

        if (nombreJugador.length() > LARGO_NOMBRE) {
            nombreJugador = nombreJugador.substring(0, LARGO_NOMBRE);
        }

        return caracteristicas + "-" + nombreJugador
                + " j" + ficha.getPlayerPlaced().getNumPlayer();
    }
    // === FIN CODIGO AGREGADO =========================
    // Fin cambios matriz de fichas

    // Cambios verificar ganador [se agregan los metodos que revisan fila, columna y diagonales para detectar 4 fichas con un atributo en comun]
    /**
     * Revisa si las 4 fichas de una linea (fila, columna o diagonal)
     * comparten al menos una caracteristica. Si alguna casilla de la linea
     * todavia esta vacia, esa linea no puede ser ganadora todavia.
     *
     * @param linea las 4 fichas de una fila, columna o diagonal
     * @return true si las 4 fichas comparten tamano, color, forma o agujero
     */
    private boolean lineaGanadora(Piece[] linea) {
        for (Piece ficha : linea) {
            if (ficha == null) {
                return false;
            }
        }

        boolean mismoTamano = true;
        boolean mismoColor = true;
        boolean mismaForma = true;
        boolean mismoAgujero = true;

        for (int i = 1; i < linea.length; i++) {
            mismoTamano &= linea[0].getSize().equals(linea[i].getSize());
            mismoColor &= linea[0].getColor().equals(linea[i].getColor());
            mismaForma &= linea[0].getForma().equals(linea[i].getForma());
            mismoAgujero &= linea[0].isAgujero() == linea[i].isAgujero();
        }

        return mismoTamano || mismoColor || mismaForma || mismoAgujero;
    }

    /**
     * Verifica si la ultima ficha colocada en (fila, columna) completo una
     * linea ganadora. Solo hace falta revisar la fila, la columna y las
     * diagonales que pasan por esa casilla: cualquier otra linea no pudo
     * cambiar de estado en esta jugada.
     *
     * @param fila fila de la ultima ficha colocada (0 a 3)
     * @param columna columna de la ultima ficha colocada (0 a 3)
     * @return true si esa jugada completo una fila, columna o diagonal
     * ganadora
     */
    public boolean hayGanador(int fila, int columna) {

        Piece[] filaCompleta = casillas[fila];

        Piece[] columnaCompleta = new Piece[4];
        for (int i = 0; i < 4; i++) {
            columnaCompleta[i] = casillas[i][columna];
        }

        if (lineaGanadora(filaCompleta) || lineaGanadora(columnaCompleta)) {
            return true;
        }

        //diagonal principal: solo se revisa si la casilla esta sobre ella
        if (fila == columna) {
            Piece[] diagonalPrincipal = new Piece[4];
            for (int i = 0; i < 4; i++) {
                diagonalPrincipal[i] = casillas[i][i];
            }
            if (lineaGanadora(diagonalPrincipal)) {
                return true;
            }
        }

        //diagonal secundaria: solo se revisa si la casilla esta sobre ella
        if (fila + columna == 3) {
            Piece[] diagonalSecundaria = new Piece[4];
            for (int i = 0; i < 4; i++) {
                diagonalSecundaria[i] = casillas[i][3 - i];
            }
            if (lineaGanadora(diagonalSecundaria)) {
                return true;
            }
        }

        return false;
    }
    // Fin cambios verificar ganador

}
