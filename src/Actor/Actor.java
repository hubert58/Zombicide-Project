/**
 * The Actor class is an abstract class representing an actor in a game.
 * It has a role, hit points (hp), and coordinates (coord) on the game board.
 */
package Actor;

import board.Vector2;
import Miscellaneous.Converter;
import board.Board;
import board.Room;

public abstract class Actor {
	/**
	 * The role of the actor in the game.
	 */
	protected String role;
	public String getRole() {
        return this.role;
    }
	/**
	 * The hit points of the actor.
	 */
	protected int hp;
	protected int hpMax;
	/**
     * Attempts to move the actor to the specified destination coordinates on the game board.
     *
     * @param coordDestination the destination coordinates for the actor
     * @param board           the game board
     * @return true if the move was successful, false otherwise
     */
	protected Vector2 coord;
	public boolean tryToMoveTo(Vector2 coordDestination, Board board) {
		if(coordDestination.x >= Board.sizeBoard || coordDestination.x<0 || coordDestination.y >= Board.sizeBoard || coordDestination.y<0) return false;
		if (coordDestination.x != coord.x && coordDestination.y != coord.y) return false;
		if(!(Math.abs(coordDestination.x - coord.x)==1 || Math.abs(coordDestination.y - coord.y)==1)) return false;
		board.getBoxAt(coord).setListSurvivor(this, false);
		coord = coordDestination;
		board.getBoxAt(coord).setListSurvivor(this, true);	
		return true;
	}
	/**
     * Attempts to move the actor in the specified direction on the game board.
     *
     * @param dir   the direction in which to move the actor
     * @param board the game board
     * @return true if the move was successful, false otherwise
     */
	public boolean tryToMoveTo(Direction dir, Board board) {
		System.out.println("LOADING");
		Vector2 coordDestination=new Vector2(coord.x,coord.y);
		boolean isDoorOpenOrigin = false;
		boolean isDoorOpenDestination = false;
		switch(dir) {
			case NORTH:
				coordDestination = new Vector2(coord.x-1,coord.y);

				if(board.getBoxAt(coord) instanceof Room) {
					Room roomref = (Room) board.getBoxAt(coord);
					if(roomref.getD_north().isOpen())isDoorOpenOrigin=true;
				}else {
					isDoorOpenOrigin=true;
				}
				if (board.getBoxAt(coordDestination) instanceof Room) {
					Room roomref = (Room) board.getBoxAt(coordDestination);
					if(roomref.getD_south().isOpen())isDoorOpenDestination=true;
				}else {
					isDoorOpenDestination=true;
				}
				break;

			case SOUTH:
				coordDestination = new Vector2(coord.x+1,coord.y);
				if(board.getBoxAt(coord) instanceof Room) {
					Room roomref = (Room) board.getBoxAt(coord);
					if(roomref.getD_south().isOpen())isDoorOpenOrigin=true;
				}else {
					isDoorOpenOrigin=true;
				}
				if (board.getBoxAt(coordDestination) instanceof Room) {
					Room roomref = (Room) board.getBoxAt(coordDestination);
					if(roomref.getD_north().isOpen())isDoorOpenDestination=true;
				}else {
					isDoorOpenDestination=true;
				}
				break;
			case WEST:
				coordDestination = new Vector2(coord.x,coord.y-1);
				if(board.getBoxAt(coord) instanceof Room) {
					Room roomref = (Room) board.getBoxAt(coord);
					if(roomref.getD_west().isOpen())isDoorOpenOrigin=true;
				}else {
					isDoorOpenOrigin=true;
				}
				if (board.getBoxAt(coordDestination) instanceof Room) {
					Room roomref = (Room) board.getBoxAt(coordDestination);
					if(roomref.getD_east().isOpen())isDoorOpenDestination=true;
				}else {
					isDoorOpenDestination=true;
				}
				break;
			case EAST:
				coordDestination = new Vector2(coord.x,coord.y+1);
				if(board.getBoxAt(coord) instanceof Room) {
					Room roomref = (Room) board.getBoxAt(coord);
					if(roomref.getD_east().isOpen())isDoorOpenOrigin=true;
				}else {
					isDoorOpenOrigin=true;
				}
				if (board.getBoxAt(coordDestination) instanceof Room) {
					Room roomref = (Room) board.getBoxAt(coordDestination);
					if(roomref.getD_west().isOpen())isDoorOpenDestination=true;
				}else {
					isDoorOpenDestination=true;
				}
				break;
			default:
				System.out.println("il est déjà à cette coordonnées"); //cas par default le survivant reste sur place
				break;
		}
		if(!isDoorOpenOrigin || !isDoorOpenDestination) {
			System.out.println("Porte bloque le passage");
			return false;
		}

		if(coordDestination.x >= Board.sizeBoard || coordDestination.x<0 || coordDestination.y >= Board.sizeBoard || coordDestination.y<0) {
			System.out.println("destination en dehors du tableau");
			return false;
		}


		if((Math.abs(coordDestination.x - coord.x)==1 || Math.abs(coordDestination.y - coord.y)==1)) {
			board.getBoxAt(coord).setListSurvivor(this, false);
			coord = coordDestination;
			board.getBoxAt(coord).setListSurvivor(this, true);
			return true;
		}
		else {
			System.out.println("case pas adjacente");
			return false;
		}
	}
	/**
     * Returns the coordinates of the actor on the game board.
     *
     * @return the coordinates of the actor
     */
	public Vector2 getCoord() {
		return coord;
	}
	/**
     * Sets the coordinates of the actor on the game board.
     *
     * @param coord the new coordinates of the actor
     */
	public void setCoord(Vector2 coord) {
		this.coord = coord;
		
	}
	/**
     * Returns a string representation of the actor.
     *
     * @return a string representation of the actor
     */
	public String toString() {
		return "abstract class,must not be use";
	}
	public void changeHp(int value) {
		hp+=value;
		if(value>0) System.out.println("Le " + role +" est soigné de "+ value);
		else System.out.println("Le " + role +" est blessé, reste "+ hp + "HP");
		if(hp<=0) {
			System.out.println("Le " + role +" est mort");
		}
		else if(hp>hpMax) {
			this.hp=hpMax;
		}
	}
}