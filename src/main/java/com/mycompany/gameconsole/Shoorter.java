/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.mycompany.gameconsole;

/**
 *
 * @author ABYUU
 */
public record Shoorter(String name) implements Player {

    boolean findPrize(){
        System.out.println("Prize found, score shold be adjusted.");
        return false;
    }
    
    
    boolean useWeapon(String weapon){
        
        System.out.println("You Shot your " + weapon);
        return false; 
    }
}
