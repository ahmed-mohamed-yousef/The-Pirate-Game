/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gameconsole;

import java.util.Scanner;

 
public final class GameConsolee <T extends Game<? extends Player>>{
    
    private final T game;
    
    private static final Scanner SCANNER = new Scanner(System.in);

    public GameConsolee(T game) {
        this.game = game;
    }
    
    public int addPlayer(){
         
        System.out.println("Enter Youer Playing name: ");
        String name = SCANNER.nextLine();
         
        System.out.println("Welcome to %s, %s!%n".formatted(game.getGameName(),name));
        return game.addPlayer(name);
    }
    
    public void playGame(int playerIndex){
        
        boolean done = false;
        
        while(!done){
            
            var gameActions = game.getGameActions(playerIndex);
            System.out.println("Select from one of the following Actions: ");
            for(Character c : gameActions.keySet()){
                String prompt = gameActions.get(c).prompt();
                System.out.println("\t" + prompt + "("+ c + ")");
            }
            System.out.println("Enter Next Action: ");
            char nextMove = SCANNER.nextLine().toUpperCase().charAt(0);
            GameAction gameAction = gameActions.get(nextMove);
            
            if(gameAction != null){
                
                System.out.println("__________________________");
                done = game.executeGameAction(playerIndex, gameAction);
                if(!done){
                    System.out.println("__________________________");
                }
            }
        }
    }
    
}  
