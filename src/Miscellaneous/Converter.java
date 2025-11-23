package Miscellaneous;
import Actor.Direction;
import board.*;
public class Converter { 
	public Converter() {
		
	}
	public Direction getDirectionFromString(String dir){
		  switch(dir){
		    case "NORTH":
		      return Direction.NORTH;
		    case "EAST":
		      return Direction.EAST;
		    case "SOUTH":
		      return Direction.SOUTH;
		    case "WEST":
		      return Direction.WEST;
		  }
		  return null;
		}
	
	public Vector2 getCoordFromDirection(Vector2 coord, Direction dir){
		  switch(dir) {
		    case NORTH:
		      return new Vector2(coord.x-1, coord.y);
		    case SOUTH:
		      return new Vector2(coord.x+1, coord.y);
		    case WEST:
		      return new Vector2(coord.x, coord.y-1);
		    case EAST:
		      return new Vector2(coord.x, coord.y+1);
		  }
		  return null;
		}
	
	public Direction getOppositeDirection(Direction dir){
		  switch(dir){
		    case NORTH:
		      return Direction.SOUTH;
		    case SOUTH:
		      return Direction.NORTH;
		    case EAST:
		      return Direction.WEST;
		    case WEST:
		      return Direction.EAST;
		  }
		  return null;
		}
	
}
