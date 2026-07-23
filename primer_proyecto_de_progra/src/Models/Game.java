/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Models;

 // @author kecac

import java.util.concurrent.ThreadLocalRandom;

 
public class Game {

    private Player[] players = {new Player(), new Player()};
    private Table table ;

    public Game(Table table) {
        this.table = table;
    }

    public Game() {
      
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
   
    public int ranPlayer(){
    
    return ThreadLocalRandom.current().nextInt(1,3);
    
    }
    
    
    
}
