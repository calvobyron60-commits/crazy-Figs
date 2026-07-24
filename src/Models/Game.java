/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

// @author kecac
import Exptions.PieceNoFindException;
import java.util.concurrent.ThreadLocalRandom;

public class Game {
    private Player[] players = {new Player(), new Player()};
    private Table table;
    private boolean iniciado = false;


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

}
