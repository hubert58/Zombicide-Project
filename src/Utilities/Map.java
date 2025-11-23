package Utilities;

import board.Board;
import Miscellaneous.Rarity;

/**
 * A utility representing a map in the game.
 */
public class Map extends Utilities {

    /**
     * Constructor for the Map class.
     * @param board The game board to be associated with the map.
     */
    public Map() {
    	this.utilityName = "map";
    	this.rarity = Rarity.RARE;
    }
    
    public void use() {
    	
    }

	public String getUtilityName() {
		return this.utilityName;
	}

	public Rarity getRarity() {
		return this.rarity;
	}
}


