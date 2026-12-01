/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.mycompany.gameconsole;

import java.util.function.Predicate;

/**
 *
 * @author ABYUU
 */
public record GameAction(char key, String prompt, Predicate<Integer> action) {

    
}
