/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gameconsole;
     
 
public class GameConsole {

    public static void main(String[] args) {
        
//        var console = new GameConso<>(new ShooterGame("The Shootout Game"));
//        
//        int playerIndex = console.addPlayer();
//        console.playGame(playerIndex);

//          Weapon weapon = Weapon.getWeaponByChar('P');
//          System.out.println("weapon = " + weapon + ", hitPoints=" + 
//                  weapon.getHitPoints() + ", minLevel=" + weapon.getMinLevel());
//          
//          var list = weapon.getWeaponByLevel(1);
//          list.forEach(System.out::println);
//          
//          Pirate tim = new Pirate("Tim");
//          System.out.println(tim);
//          
//          PirateGame.getTowns(0).forEach(t -> System.out.println(t.information()));
//          System.out.println("_______________________________________");
//          PirateGame.getTowns(1).forEach(t -> System.out.println(t.information()));
//          
           
          var console = new GameConsolee<>(new PirateGame("The Pirate Game"));
          int playerIndex = console.addPlayer();
          console.playGame(playerIndex);
          
          
    }
} 
