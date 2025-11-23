package Utilities;
import Actor.*;
import Miscellaneous.Rarity;
import board.Board;

public abstract class Utilities {
	protected String utilityName;
	protected Rarity rarity;
	
	public Utilities() {
		
	}
	
    public void use(Survivor survivor, Board board) {
    	
    }
    public String toString() {
    	return utilityName;
    }
    
}
