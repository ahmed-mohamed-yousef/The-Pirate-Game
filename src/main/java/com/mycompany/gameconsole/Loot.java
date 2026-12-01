/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.mycompany.gameconsole;

/**
 *
 * @author ABYUU
 */
public enum Loot {
    
    SILVER_COIN(5),
    GOLD_COIN(10),
    GOLD_RING(125),
    PEARL_NECKLACE(250),
    GOLD_BAR(500);

    private final int worth;
    

    Loot(int worth) {
        this.worth = worth;
    }

    public int getWorth() {
        return worth;
    }
    
    
    
}
