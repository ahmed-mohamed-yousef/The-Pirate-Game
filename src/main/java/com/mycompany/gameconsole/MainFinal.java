/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gameconsole;

//class SpecialGameConsole<T extends Game<? extends Player>>
//        extends GameConsolee<Game<? extends Player>> {
//
//    public SpecialGameConsole(T game) {
//        super(game);
//    }
//}

public class MainFinal {
    public static void main(String[] args) {
        GameConsolee<PirateGame> game =
        new GameConsolee<>(new PirateGame("Pirate Game"));
    }
}
