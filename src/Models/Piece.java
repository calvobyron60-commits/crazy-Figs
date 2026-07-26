/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

// @author kecac
public class Piece extends Figure {

    private Integer identifier;
    //queda en true cuando la ficha ya fue colocada en el tablero, para que no
    //pueda volver a elegirse durante la partida
    private boolean usada;
    private Player playerPlaced;

    protected Piece(int identifier, String size, String color, String forma, boolean agujero) {
        super(size, color, forma, agujero);
        this.identifier = identifier;
        this.usada = false;
    }

    protected Piece() {
        super();
        this.identifier = null;
        this.usada = false;
    }

    public Integer getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Integer identifier) {
        this.identifier = identifier;
    }

    public boolean isUsada() {
        return usada;
    }

    public void setUsada(boolean usada) {
        this.usada = usada;
    }

    public void PieceInformation() {

        System.out.println("Identidicador: " + identifier + "\n"
                + " Tamano: " + super.getSize() + "\n"
                + "Color: " + super.getColor() + "\n"
                + "Forma: " + super.getForma() + "\n"
                + "agujero: " + super.isAgujero());

    }

    public Player getPlayerPlaced() {
        return playerPlaced;
    }

    public void setPlayerPlaced(Player playerPlaced) {
        this.playerPlaced = playerPlaced;
    }

 
    
    
    

}
