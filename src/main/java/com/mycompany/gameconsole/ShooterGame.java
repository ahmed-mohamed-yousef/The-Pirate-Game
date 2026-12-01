 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gameconsole;

import java.util.LinkedHashMap;
import java.util.Map;

 
public final class ShooterGame extends Game <Shoorter>{

    public ShooterGame(String gameName) {
        super(gameName);
    }

    @Override
    public Shoorter createNewPlayer(String name) {
        return new Shoorter(name);
     }

    @Override
    public Map<Character, GameAction> getGameActions(int playerIdex) {
         
        var map = new LinkedHashMap<>(Map.of(
        'F', new GameAction('F', "Find Prize", this::findPrize),
        'S', 
         new GameAction('S', "use your gun", this::useWeapon)
        ));
        map.putAll(getStandardActions());
        return map;
    }
    
    public boolean findPrize(int playerIndex){
        
        return getPlayer(playerIndex).findPrize();
    }
    
    public boolean useWeapon(int playerIndex){
        
        return getPlayer(playerIndex).useWeapon("pistol");
    }
    
    
}
