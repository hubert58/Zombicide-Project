package Utilities;
import Actor.*;
import Actor.Survivor;
import Miscellaneous.Converter;
import board.Room;
import board.Street;
import board.Vector2;
import board.Board;
import java.util.Scanner;


public class MasterKey extends Utilities{
	Door door;
	
    public MasterKey() {
    	
    }
    
	public void use(Survivor survivor, Board board){
		System.out.println("Quelle direction pour utiliser la masterKey? : ");
	  Scanner scanner = new Scanner(System.in);
	  Converter converter = new Converter(); 
	  Direction dir = converter.getDirectionFromString(scanner.next());
	  //vérifier si dir est correct
	  Vector2 coordOrigin = survivor.getCoord();
	  Vector2 coordDest = converter.getCoordFromDirection(coordOrigin, dir);
	  boolean doorDestroyed = false;
	  if(board.getBoxAt(coordOrigin) instanceof Room) {
		  Room roomrefOrigin = (Room) board.getBoxAt(coordOrigin);
		  if(!roomrefOrigin.getD(dir).isOpen()) {
			  roomrefOrigin.getD(dir).demolish();
			  doorDestroyed = true;
			  System.out.println("Porte détruite");
		  }
		  else {
			  System.out.println("Porte déjà détruite");
		  }
	  }
	  dir = converter.getOppositeDirection(dir);
	  if(board.getBoxAt(coordDest) != null) {
		  if(board.getBoxAt(coordDest) instanceof Room) {
			  Room roomrefDest = (Room) board.getBoxAt(coordDest);
			  if(!roomrefDest.getD(dir).isOpen()) {
				  roomrefDest.getD(dir).demolish();
				  doorDestroyed= true;
				  System.out.println("Porte détruite");
			  }
			  else {
				  System.out.println("Porte déjà détruite");
			  }
		  }
		  
	  }else {
		  System.out.println("Exterieur du plateau");
	  }
	  
	  
	  if(!doorDestroyed) {
		  System.out.println("Pas de porte dans cette direction");
	  }
	  }
}
