/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.gameconsole;

import java.util.function.Predicate;

/**
 *
 * @author ABYUU
 */
public sealed interface SealedInterface permits BetterInterface, StringChecker{
    
    boolean testData(Predicate<String> p, String... strings);
}
 