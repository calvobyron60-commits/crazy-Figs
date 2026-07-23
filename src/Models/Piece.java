/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

// @author kecac
public class Piece extends Figure {

    private Integer identifier;

    protected Piece(int identifier, String size, String color, String forma, boolean agujero) {
        super(size, color, forma, agujero);
        this.identifier = identifier;
    }

    protected Piece() {
        super();
        this.identifier = null;
    }

    public Integer getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Integer identifier) {
        this.identifier = identifier;
    }

    public void PieceInformation() {

        System.out.println("Identidicador: " + identifier + "\n"
                + " Tamano: " + super.getSize() + "\n"
                + "Color: " + super.getColor() + "\n"
                + "Forma: " + super.getForma() + "\n"
                + "agujero: " + super.isAgujero());

    }

}
