/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

/**
 *
 * @author byron
 */
public abstract class Figure {
    
    private String size;
    private String color;
    private String forma;
    private boolean agujero;

    public Figure(){
        
    }
    
    protected Figure(String size, String color, String forma, boolean agujero) {
        this.size = size;
        this.color = color;
        this.forma = forma;
        this.agujero = agujero;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getForma() {
        return forma;
    }

    public boolean isAgujero() {
        return agujero;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setForma(String forma) {
        this.forma = forma;
    }

    public void setAgujero(boolean agujero) {
        this.agujero = agujero;
    }
    
}
