package Actor;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

import board.Board;
import board.Room;
import board.Vector2;

/**
 * The Zombie class is an abstract class representing a zombie in the game.
 * It extends the Actor class and has properties for damage, role, and hit points.
 */
public abstract class Zombie extends Actor {
    /**
     * The amount of damage the zombie can inflict.
     */
    protected int damage;

    /**
     * The role of the zombie in the game.
     */
    
    private int id;

    /**
     * The coordinates of the zombie on the game board.
     */

    /**
     * Constructs a new Zombie object with the specified hit points, damage, and role.
     *
     * @param hp      the hit points of the zombie
     * @param damage  the amount of damage the zombie can inflict
     * @param role    the role of the zombie in the game
     */
    public Zombie(int hp, int damage, String role, Vector2 coord) {
        this.hp = hp;
        this.hpMax=hp;
        this.damage = damage;
        this.role = role;
        this.coord = coord;
        id = ThreadLocalRandom.current().nextInt(100, 1000);
    }

    /**
     * Returns the hit points of the zombie.
     *
     * @return the hit points of the zombie
     */
    public int getHp() {
        return this.hp;
    }

    public int getHealth() {
        return this.hp;
    }

    public int getAttack() {
        return this.damage;
    }

    public String getName() {
        return this.role;
    }

    public Vector2 getCoord() {
        return this.coord;
    }
    
    /**
     * Returns the damage that the zombie can inflict.
     *
     * @return the damage that the zombie can inflict
     */
    public int getDamage() {
        return this.damage;
    }

    /**
     * Returns a string representation of the zombie, which is its role.
     *
     * @return a string representation of the zombie
     */
    public String toString() {
        return role + id;
    }
    public boolean tryToMoveTo(Direction dir, Board board) {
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
				break;
		}
		if(!isDoorOpenOrigin || !isDoorOpenDestination) {
			return false;
		}

		if(coordDestination.x >= Board.sizeBoard || coordDestination.x<0 || coordDestination.y >= Board.sizeBoard || coordDestination.y<0) {
			return false;
		}


		if((Math.abs(coordDestination.x - coord.x)==1 || Math.abs(coordDestination.y - coord.y)==1)) {
			board.getBoxAt(coord).setListZombie(this, false);
			coord = coordDestination;
			board.getBoxAt(coord).setListZombie(this, true);
			return true;
		}
		else {
			System.out.println("case pas adjacente");
			return false;
		}
	}
    
    public boolean tryToAttack(Board board) {
    	ArrayList<Actor> listeSurvivors=board.getBoxAt(this.coord).getListSurvivor();
    	boolean valid = listeSurvivors.size()>0;
    	if(valid) {
    		int indexTarget = ThreadLocalRandom.current().nextInt(0, listeSurvivors.size());
    		listeSurvivors.get(indexTarget).changeHp(-damage);
    	}
    	return valid;
    }
    
    public boolean think(Board board,Vector2 coordNoisiest) {
    	if(tryToAttack(board)) return false;
    	int xDiff=Math.abs(this.coord.x-coordNoisiest.x);
    	int yDiff=Math.abs(this.coord.y-coordNoisiest.y);
    	if(xDiff>yDiff) {
    		if (this.coord.x>coordNoisiest.x) {
				return this.tryToMoveTo(Direction.NORTH, board);
			}
    		else {
    			return this.tryToMoveTo(Direction.SOUTH, board);
    		}
    	}
    	else {
    		if (this.coord.y>coordNoisiest.y) {
    			return this.tryToMoveTo(Direction.WEST, board);
			}
    		else {
    			return this.tryToMoveTo(Direction.EAST, board);
    		}
    	}
    	
    	 
    }
}