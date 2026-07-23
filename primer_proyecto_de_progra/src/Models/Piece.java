/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

// @author kecac
public class Piece extends Figure {

    private String name;
    private Integer identifier;

    protected Piece(String name, int identifier, String size, String color, String forma, boolean agujero) {
        super(size, color, forma, agujero);
        this.name = name;
        this.identifier = identifier;
    }

    protected Piece() {
        super();
        this.name = "";
        this.identifier = null ;
    }
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Integer identifier) {
        this.identifier = identifier;
    }

    
    
    
}
