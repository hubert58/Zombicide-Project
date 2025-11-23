package board;
import java.util.ArrayList;

import Actor.Actor;
import Actor.Zombie;
import Utilities.Utilities;
import Weapons.Weapons;

/**
 * The Box class is an abstract class that represents a cell on the game board.
 * It contains lists of actors (survivors and zombies), utilities, and weapons.
 */
public abstract class Box {
    /**
     * The list of survivors in this box.
     */
    private ArrayList<Actor> listSurvivor = new ArrayList<Actor>();

    /**
     * The list of zombies in this box.
     */
    private ArrayList<Zombie> listZombie = new ArrayList<Zombie>();

    /**
     * The list of utilities in this box.
     */
    private ArrayList<Utilities> listUtilities = new ArrayList<Utilities>();

    /**
     * The list of weapons in this box.
     */
    private ArrayList<Weapons> listWeapons = new ArrayList<Weapons>();
    private float noise;
    
    protected Vector2 coord;
    public Vector2 getCoord() {
		return coord;
	}

	public void setCoord(Vector2 coord) {
		this.coord = coord;
	}

	/**
     * Constructs a new Box object.
     */
    public Box() {
    }

    /**
     * Returns the list of survivors in this box.
     *
     * @return the list of survivors in this box
     */
    public ArrayList<Actor> getListSurvivor() {
        return listSurvivor;
    }

    /**
     * Adds or removes a survivor from the list of survivors in this box.
     *
     * @param survivor the survivor to be added or removed
     * @param adding   true if the survivor should be added, false if it should be removed
     */
    public void setListSurvivor(Actor survivor, Boolean adding) {
        if (adding) {
            listSurvivor.add(survivor);
        } else {
            listSurvivor.remove(survivor);
        }
    }

    /**
     * Returns the list of zombies in this box.
     *
     * @return the list of zombies in this box
     */
    public ArrayList<Zombie> getListZombie() {
        return listZombie;
    }

    /**
     * Adds or removes a zombie from the list of zombies in this box.
     *
     * @param zombie the zombie to be added or removed
     * @param adding true if the zombie should be added, false if it should be removed
     */
    public void setListZombie(Zombie zombie, Boolean adding) {
        if (adding) {
            listZombie.add(zombie);
        } else {
            listZombie.remove(zombie);
        }
    }

    /**
     * Returns the list of utilities in this box.
     *
     * @return the list of utilities in this box
     */
    public ArrayList<Utilities> getListUtilities() {
        return listUtilities;
    }

    /**
     * Adds or removes a utility from the list of utilities in this box.
     *
     * @param utility the utility to be added or removed
     * @param adding  true if the utility should be added, false if it should be removed
     */
    public void setListUtilities(Utilities utility, Boolean adding) {
        if (adding) {
            listUtilities.add(utility);
        } else {
            listUtilities.remove(utility);
        }
    }

    /**
     * Returns the list of weapons in this box.
     *
     * @return the list of weapons in this box
     */
    public ArrayList<Weapons> getListWeapons() {
        return listWeapons;
    }

    /**
     * Adds or removes a weapon from the list of weapons in this box.
     *
     * @param weapon the weapon to be added or removed
     * @param adding true if the weapon should be added, false if it should be removed
     */
    public void setListWeapons(Weapons weapon, Boolean adding) {
        if (adding) {
            listWeapons.add(weapon);
        } else {
            listWeapons.remove(weapon);
        }
    }
    
    public float getNoise() {
    	return this.noise;
    }
    
    public void setNoise(float noi) {
    	this.noise=noi;
    }
    public void addNoise(float noi) {
    	this.noise+=noi;
    }
    
    /**
     * Returns a character array representing the specified layer of the box.
     *
     * @param layer the layer to be displayed (0 for top, 1 for middle, 2 for bottom)
     * @return a character array representing the specified layer of the box
     */
    public char[] showLayer(int layer) {
        return new char[3];
    }

    /**
     * Returns a string representation of the contents of the box.
     *
     * @return a string representation of the contents of the box
     */
    public String toString() {
        String res = "";
        res += "contenu de la salle : \nSurvivant : \n";
        for (int i = 0; i < listSurvivor.size(); i++) {
            res += listSurvivor.get(i).toString() + "\n";
        }
        res += "zombie(s) :\n";
        for (int i = 0; i < listZombie.size(); i++) {
            res += listZombie.get(i).toString() + "\n";
        }
        res += "arme(s) :\n";
        for (int i = 0; i < listWeapons.size(); i++) {
            res += listWeapons.get(i).toString() + "\n";
        }
        res += "outil(s) :\n";
        for (int i = 0; i < listUtilities.size(); i++) {
            res += listUtilities.get(i).toString() + "\n";
        }
        return res;
    }
}
	
	 /*public Door getD(Direction dir){
		  swtich(dir){
		  }
		}
}*/