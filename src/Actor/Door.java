/**
 * The Door class represents a door in a game, which is a type of actor.
 * It has hit points (hp) that determine whether the door is open or not.
 */
package Actor;

import board.Board;

public class Door extends Actor {

	/**
	 * Creates a new door with 1 hit point.
	 */
	public Door() {
		this.hp=1;
		this.hpMax=hp;
	}

	/**
	 * Returns true if the door is open (hit points are less than or equal to 0), false otherwise.
	 * @return true if the door is open, false otherwise
	 */
	public boolean isOpen() {
		return this.hp<=0;
	}

	/**
	 * Sets the hit points of the door to 0, indicating that the door is open.
	 */
	public void demolish() {
		this.hp=0;
	}
	
}