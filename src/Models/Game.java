/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

// @author kecac
import Exptions.PieceNoFindException;
import Exptions.PieceSelectedDifferentException;
import java.util.concurrent.ThreadLocalRandom;

public class Game {
    private Player[] players = {new Player(), new Player()};
    private Table table;
    private boolean iniciado = false;
    // Cambios estado de fin de partida [bandera separada de "iniciado" para bloquear el tablero cuando la partida ya termino en victoria o empate]
    private boolean terminado = false;
    // Fin cambios estado de fin de partida
    //ficha que el rival eligio para que la coloque el jugador en turno.
    //Si es null todavia no se eligio ninguna (fase de seleccion).
    private Piece pSelected;


    public Game() {
        this.table = new Table();
    }

    public Player[] getPlayers() {
        return players;
    }

    public void setPlayers(Player[] players) {
        this.players = players;
    }

    public Table getTable() {
        return table;
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public int ranPlayer() {

        return ThreadLocalRandom.current().nextInt(1, 3);

    }

    // === INICIO CODIGO AGREGADO (===
    public boolean isIniciado() {
        return iniciado;
    }

    public void setIniciado(boolean iniciado) {
        this.iniciado = iniciado;
    }
    // === FIN CODIGO AGREGADO ===

    // Cambios getters/setters terminado [acceso a la bandera de fin de partida]
    public boolean isTerminado() {
        return terminado;
    }

    public void setTerminado(boolean terminado) {
        this.terminado = terminado;
    }
    // Fin cambios getters/setters terminado

    public void crearFichas() {

        int id = 1;
        String size[] = {"Grande", "Pequeno"};
        String color[] = {"Cyan", "Naranja"};
        String forma[] = {"Cuadrado", "Circulo"};
        boolean agujero[] = {false, true};

        for (String formaFi : forma) {
            for (String sizeFi : size) {
                for (String colorFi : color) {
                    for (boolean aguejeroFi : agujero) {

                        Piece piece = new Piece(id, sizeFi, colorFi, formaFi, aguejeroFi);
                        table.getPieces().add(piece);
                        id++;
                    }
                }
            }
        }

    }

    public Piece findPiece(String size, String color, String forma, boolean agujero) throws PieceNoFindException {
        boolean noFind;
        for (Piece p : table.getPieces()) {
            if (p.getSize().equalsIgnoreCase(size) && p.getColor().equalsIgnoreCase(color) && p.getForma().equalsIgnoreCase(forma) && p.isAgujero() == agujero) {
                return p;
            }
        }
        noFind = true;
        if (noFind == true) {
            throw new PieceNoFindException("Piece no encontrada, los colores disponibles son Cyan y Naranja, ");
        }
        return null;
    }

    public void pasarturno() {

        if (players[0].isTurno()) {//si devuelve true entra buena practica
            players[0].setTurno(false);//jug 1
            players[1].setTurno(true);//jug 2

        } else {
            players[1].setTurno(false);//jug 2
            players[0].setTurno(true);//jug 1
        }

    }

    /**
     * Devuelve el jugador que tiene el turno, es decir el que debe colocar en
     * el tablero la ficha que le indico su rival.
     *
     * @return jugador en turno
     */
    public Player getJugadorActual() {
        if (players[0].isTurno()) {
            return players[0];
        }
        return players[1];
    }

    /**
     * Devuelve el jugador que NO tiene el turno. Es quien debe elegir la ficha
     * que su rival tendra que colocar en el tablero.
     *
     * @return jugador rival del que esta en turno
     */
    public Player getJugadorRival() {
        if (players[0].isTurno()) {
            return players[1];
        }
        return players[0];
    }

    /**
     * Registra la ficha que el jugador rival elige para que el jugador en
     * turno la coloque en el tablero. El turno no cambia aqui: cambia recien
     * cuando la ficha queda colocada en una casilla.
     *
     * @param p ficha elegida para el jugador en turno
     * @throws PieceSelectedDifferentException si el juego no ha iniciado, si
     * la ficha no existe, si ya fue usada, o si ya hay otra ficha elegida
     * pendiente de colocar
     */
    public void pieceSelected(Piece p) throws PieceSelectedDifferentException {

        if (!iniciado) {
            throw new PieceSelectedDifferentException("Debe iniciar el juego antes de elegir una ficha.");
        }

        // Cambios bloqueo tras fin de partida [no se puede elegir una ficha si la partida ya termino en victoria o empate]
        if (terminado) {
            throw new PieceSelectedDifferentException("La partida ya finalizo. Use Reiniciar o Abortar para jugar de nuevo.");
        }
        // Fin cambios bloqueo tras fin de partida

        if (p == null) {
            throw new PieceSelectedDifferentException("La ficha indicada no existe.");
        }

        if (p.isUsada()) {
            throw new PieceSelectedDifferentException("Esa ficha ya fue colocada en el tablero, elija otra.");
        }

        if (pSelected != null) {
            throw new PieceSelectedDifferentException("Ya hay una ficha elegida. "
                    + getJugadorActual().getName() + " debe colocarla antes de elegir otra.");
        }

        pSelected = p;
    }

    public Piece getpSelected() {
        return pSelected;
    }

    public void setpSelected(Piece pSelected) {
        this.pSelected = pSelected;
    }
    
    public int playerConcurrent(){
    
        if (players[0].isTurno()) {
            return players[0].getNumPlayer();
        }
    
        return players[1].getNumPlayer();
    }

}
