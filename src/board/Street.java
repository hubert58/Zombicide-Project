/**
 * The Street class represents a street on the game board. It extends the Box class and has a boolean
 * variable to represent whether the manhole cover is present or not.
 */
package board;

import java.util.concurrent.ThreadLocalRandom;

import Actor.Abomination;
import Actor.Hefty;
import Actor.Runners;
import Actor.Walkers;

public class Street extends Box {

    /**
     * The boolean variable representing whether the manhole cover is present on the street.
     */
    Boolean manholeCover;

    /**
     * Returns true if the manhole cover is present on the street, false otherwise.
     *
     * @return a boolean indicating whether the manhole cover is present on the street.
     */
    public boolean isManHoleCover() {
        return manholeCover;
    }

    /**
     * Creates a new Street object with the specified manhole cover status.
     *
     * @param manholeCover the boolean value indicating whether the manhole cover is present on the street.
     */
    public Street(Boolean manholeCover, Vector2 coord) {
    	this.coord = coord;
        this.manholeCover = manholeCover;
    }

    /**
     * Returns a character array representing the specified layer of the street.
     *
     * @param layer the layer to be displayed (0 for top, 1 for middle, 2 for bottom)
     * @return a character array representing the specified layer of the street
     */
    public char[] showLayer(int layer) {
        char[] res = new char[3]; // Assuming each layer has 3 characters
        if (layer == 0) {
            res[0] = ' '; // Set character at index 0 to space
            res[1] = ' '; // Set character at index 1 to space
            res[2] = ' '; // Set character at index 2 to space
        }
        else if (layer == 1) {
            res[0] = ' '; // Set character at index 0 to space
            if(manholeCover)res[1] = 'O'; // Set character at index 1 to 'O' if manhole cover is present
            else res[1] = 'S'; // Set character at index 1 to 'S' if manhole cover is not present
            res[2] = ' '; // Set character at index 2 to space
        }
        else{
            res[0] = ' '; // Set character at index 0 to space
            res[1] = ' '; // Set character at index 1 to space
            res[2] = ' '; // Set character at index 2 to space
        }
        return res;
    }
    /**
     * Creates zombies on the manhole cover of the street.
     */
    public void CreateZombiesManhole() {
    	int nbClassicZombie=ThreadLocalRandom.current().nextInt(1, 4);
		for(int i = 0; i<nbClassicZombie;i++) {
			if (ThreadLocalRandom.current().nextInt(0, 100)<=50) setListZombie(new Walkers(this.coord), true);
			else setListZombie(new Runners(this.coord), true);
		}
		if (ThreadLocalRandom.current().nextInt(0, 100)<=30) {
			if (ThreadLocalRandom.current().nextInt(0, 100)<=50) setListZombie(new Abomination(this.coord), true);
			else setListZombie(new Hefty(this.coord), true);
		}
    }
}