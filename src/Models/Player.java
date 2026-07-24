/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Models;

 // @author kecac
 
public class Player {

    private String name;
    private Integer numPlayer;
    private boolean turno;
    private int puntos;

    protected Player(String name, Integer numPlayer, boolean turno, int puntos) {
        this.name = name;
        this.numPlayer = numPlayer;
        this.turno = turno;
        this.puntos = puntos;
    }
   
    public Player() {
        this.name = "";
        this.numPlayer = null;
        this.turno = false;
        this.puntos = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getNumPlayer() {
        return numPlayer;
    }

    public void setNumPlayer(Integer numPlayer) {
        this.numPlayer = numPlayer;
    }

    public boolean isTurno() {
        return turno;
    }

    public void setTurno(boolean turno) {
        this.turno = turno;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
    
    
       
       
    
}
