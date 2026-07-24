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
    private ArrayList<Piece> pieces = new ArrayList<Piece>();
    private int casillas[][] = new int[4][4];

    public Table() {
    }

    

    public int[][] getCasillas() {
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
    // 0 = casilla vacia, cualquier otro valor = identificador del jugador/ficha
    // que quedo colocada ahi.
    /**
     * Coloca en la matriz oculta el valor de la ficha/jugador que ocupa una
     * casilla especifica.
     *
     * @param fila fila de la matriz (0 a 3)
     * @param columna columna de la matriz (0 a 3)
     * @param idFicha identificador del jugador o ficha colocada
     * @return true si se pudo colocar, false si la casilla ya estaba ocupada
     * o si la posicion no es valida
     */
    public boolean colocarFicha(int fila, int columna, int idFicha) {
        if (fila < 0 || fila > 3 || columna < 0 || columna > 3) {
            return false;
        }

        if (casillas[fila][columna] != 0) {
            //la casilla ya fue ocupada anteriormente, no se sobreescribe
            return false;
        }

        casillas[fila][columna] = idFicha;
        return true;
    }

    /**
     * Devuelve el valor guardado en la matriz oculta para una casilla.
     *
     * @param fila fila de la matriz (0 a 3)
     * @param columna columna de la matriz (0 a 3)
     * @return 0 si la casilla esta vacia, o el identificador guardado
     */
    public int obtenerFicha(int fila, int columna) {
        if (fila < 0 || fila > 3 || columna < 0 || columna > 3) {
            return 0;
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
        for (int[] filaCasillas : casillas) {
            for (int valor : filaCasillas) {
                if (valor == 0) {
                    return false;
                }
            }
        }
        return true;
    }
    // === FIN CODIGO AGREGADO =========================

}
