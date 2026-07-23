/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

/**
 *
 * @author byron
 */
public class Table {
    
    private Piece piece;
    private int casillas[][] = new int[4][4];

    public Table() {
    }

    public Piece getPiece() {
        return piece;
    }

    public int[][] getCasillas() {
        return casillas;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }
    
    
    
    
}
