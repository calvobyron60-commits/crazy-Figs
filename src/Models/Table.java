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

   
    
    
    
}
