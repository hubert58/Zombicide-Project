/**
 * The Room class represents a room in the game board. It extends the Box class and has four boolean variables
 * to represent the presence or absence of doors in the north, west, south, and east directions.
 */
package board;

import java.util.concurrent.ThreadLocalRandom;

import Actor.Abomination;
import Actor.Direction;
import Actor.Door;
import Actor.Hefty;
import Actor.Runners;
import Actor.Walkers;

public class Room extends Box {
	private Door d_north;
	private Door d_west;
	private Door d_south;
	private Door d_east;

	/**
	 * Creates a new Room object with the specified door configurations.
	 *
	 * @param d_north the boolean value indicating whether there is a door to the north of the room
	 * @param d_west the boolean value indicating whether there is a door to the west of the room
	 * @param d_south the boolean value indicating whether there is a door to the south of the room
	 * @param d_east the boolean value indicating whether there is a door to the east of the room
	 *//*
	public Room(Door d_north, Door d_west, Door d_south, Door d_east, Vector2 coord) {
		this.coord = coord;
		this.d_north=d_north;
		this.d_west=d_west;
		this.d_south=d_south;
		this.d_east=d_east;
		constructeurComplementaire();
	}*/

	/**
	 * Creates a new Room object with all doors present. This constructor is used for testing purposes.
	 */
	public Room(Vector2 coord) {
		this.coord = coord;
		this.d_north=new Door();
		this.d_west=new Door();
		this.d_south=new Door();
		this.d_east=new Door();
	}
	
	public void constructeurComplementaire() {
		int nbClassicZombie=ThreadLocalRandom.current().nextInt(1, 4);
        //System.out.println( " spawn "+ nbClassicZombie + " zombies");

		for(int i = 0; i<nbClassicZombie;i++) {
			if (ThreadLocalRandom.current().nextInt(0, 100)<=50) setListZombie(new Walkers(this.coord), true);
			else setListZombie(new Runners(this.coord), true);
		}
		if (ThreadLocalRandom.current().nextInt(0, 100)<=30) {
			if (ThreadLocalRandom.current().nextInt(0, 100)<=50) setListZombie(new Abomination(this.coord), true);
			else setListZombie(new Hefty(this.coord), true);
		}
		
	}
	/**
	 * Returns a character array representing the specified layer of the room.
	 *
	 * @param layer the layer to be displayed (0 for top, 1 for middle, 2 for bottom)
	 * @return a character array representing the specified layer of the room
	 */
	public char[] showLayer(int layer) {
		char[] res = new char[3]; // Assuming each layer has 3 characters
		if (layer == 0) {
			if(!d_north.isOpen()) {
				res[1] = '═';
			}
			else {
				res[1] = ' ';
			}
			res[0] = ' '; // Set character at index 0 to space
			res[2] = ' '; // Set character at index 2 to space
		}
		else if (layer == 1) {
			if(!d_west.isOpen()) {
				res[0] = '║';
			}
			else {
				res[0] = ' ';
			}
			if(!d_east.isOpen()) {
				res[2] = '║';
			}
			else {
				res[2] = ' ';
			}
			res[1] = 'R'; // Set character at index 1 to space
		}
		else{
			if(!d_south.isOpen()) {
				res[1] = '═';
			}
			else {
				res[1] = ' ';
			}
			res[0] = ' '; // Set character at index 0 to space
			res[2] = ' '; // Set character at index 2 to space
		}
		return res;
	}
	/**
     * Returns the door to the north of the room.
     *
     * @return the door to the north of the room
     */
    public Door getD_north() {
        return d_north;
    }

    /**
     * Sets the door to the north of the room.
     *
     * @param d_north the new door to the north of the room
     */
    public void setD_north(Door d_north) {
        this.d_north = d_north;
    }

    /**
     * Returns the door to the west of the room.
     *
     * @return the door to the west of the room
     */
    public Door getD_west() {
        return d_west;
    }

    /**
     * Sets the door to the west of the room.
     *
     * @param d_west the new door to the west of the room
     */
    public void setD_west(Door d_west) {
        this.d_west = d_west;
    }

    /**
     * Returns the door to the south of the room.
     *
     * @return the door to the south of the room
     */
    public Door getD_south() {
        return d_south;
    }

    /**
     * Sets the door to the south of the room.
     *
     * @param d_south the new door to the south of the room
     */
    public void setD_south(Door d_south) {
        this.d_south = d_south;
    }

    /**
     * Returns the door to the east of the room.
     *
     * @return the door to the east of the room
     */
    public Door getD_east() {
        return d_east;
    }

    /**
     * Sets the door to the east of the room.
     *
     * @param d_east the new door to the east of the room
     */
    public void setD_east(Door d_east) {
        this.d_east = d_east;
    }

    /**
     * Returns the door in the specified direction.
     *
     * @param dir the direction of the door to be returned
     * @return the door in the specified direction, or null if the direction is invalid
     */
	 public Door getD(Direction dir){
		  switch(dir){
		    case NORTH:
		      return this.d_north;
		    case SOUTH:
		      return this.d_south;
		    case EAST:
		      return this.d_east;
		    case WEST:
		      return this.d_west;
		  }
		  return null;
		}
	
	
}