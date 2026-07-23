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

    protected Player(String name, Integer numPlayer, boolean turno) {
        this.name = name;
        this.numPlayer = numPlayer;
        this.turno = turno;
    }
   
    public Player() {
        this.name = "";
        this.numPlayer = null;
        this.turno = false;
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
    
    public boolean GetTurno(){
        return this.turno;
    } 
       
       
    
}
