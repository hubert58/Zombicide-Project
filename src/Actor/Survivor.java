/**
 * Package for defining actors in the game.
 */
package Actor;
import board.*;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Scanner;

import board.Vector2;
import Weapons.*;
import Utilities.*;

/**
 * A survivor entity in the game.
 */
public class Survivor extends Actor{
	
	private Weapons weapon;
	private Utilities utility;
	private int bagMaxSize;
	private int nbAction;
	private int xp;
	private ArrayList<Utilities> bag = new ArrayList<Utilities>();
	
	// Definition of enum for roles
	public enum Role {
        HEALER, LUCKY, FIGHTER, SCOUT
    }
	// Adding roles for this survivor
	private EnumSet<Role> roles = EnumSet.noneOf(Role.class);
	 
	/**
	 * Constructor for the Survivor class.
	 * @param role The role of the survivor.
	 * @param roles The set of roles for the survivor.
	 */
	public Survivor(String role, EnumSet<Role> roles) {
		this.bagMaxSize = 5; // Default value
		this.hp = 5;
		this.hpMax=hp;
		this.nbAction = 1;
		this.role = role;
		// Initialize nbAction based on roles
		this.roles= roles;
        for (Role role2 : roles) {
            switch (role2) {
                case HEALER:
                    // Add healing action
                    break;
                case LUCKY:
                    // Logic for lucky survivor
                    break;
                case FIGHTER:
                    // Logic for fighter survivor
                    break;
                case SCOUT:
                    // Logic for scout survivor, adds a scout action that will be implemented in render 3
                    break;
            }
         }
	}
	
	/**
	 * Method to swap the current weapon of the survivor with a new one.
	 * @param lottedWeapon The new weapon to be swapped in.
	 */
	public void swapWeapon(Weapons lottedWeapon) {
		this.weapon = lottedWeapon;
	}
	
	/**
	 * Method to retrieve the survivor's current weapon.
	 * @return The current weapon of the survivor.
	 */
	public Weapons getWeapon() {
		return this.weapon;
	}
	
	/**
	 * Method to set the survivor's weapon.
	 * @param insertedWeapon The new weapon to be set for the survivor.
	 */
	public void setWeapon(Weapons insertedWeapon){
		this.weapon = insertedWeapon;
	}
	public void useWeapon(Board board) {
		this.weapon.useWeapon(board.getBoxAt(this.coord));
	}
	public Weapons swapWeapon(Board board) {
		ArrayList<Weapons> listeWeapons = board.getBoxAt(coord).getListWeapons();
		for (Weapons weapon : listeWeapons) {
	        System.out.println(weapon);
	    }

	    Scanner scanner = new Scanner(System.in);
	    int choice = scanner.nextInt();
	    scanner.close();

	    if (choice < 0 || choice >= listeWeapons.size()) {
	        System.out.println("Choix incorrect");
	        return null;
	    } else {
	        Weapons selectedWeapon = listeWeapons.remove(choice);
	        System.out.println("Vous avez choisi : " + selectedWeapon.toString());
	        return selectedWeapon;
	    }
	}
	
	/**
	 * Method to use the utility carried by the survivor.
	 */
	public void useUtility(Board board){
		this.utility.use(this, board);
	}
	
	/**
	 * Method to set the utility for the survivor.
	 * @param insertedUtilities The utility to be set for the survivor.
	 */
	public void setUtilities(Utilities insertedUtilities) {
		this.utility = insertedUtilities;
	}
	
	/**
	 * Method to swap the utility carried by the survivor.
	 */
	public void swapUtilities() {
		
	}
	
	/**
	 * Method to retrieve the utility carried by the survivor.
	 * @return The utility carried by the survivor.
	 */
	public Utilities getUtility() {
		return this.utility;
	}
	
	/**
	 * Method to loot a utility from the environment.
	 * @param lootedUtility The utility to be looted.
	 * @return True if the looting was successful, false otherwise.
	 */
	public Utilities loot(Board board) {
	    ArrayList<Utilities> listUtilitiesRoom = board.getBoxAt(coord).getListUtilities();
	    for (Utilities utility : listUtilitiesRoom) {
	        System.out.println(utility);
	    }

	    Scanner scanner = new Scanner(System.in);
	    int choice = scanner.nextInt();
	    scanner.close();

	    if (choice < 0 || choice >= listUtilitiesRoom.size()) {
	        System.out.println("Choix incorrect");
	        return null;
	    } else {
	        Utilities selectedUtility = listUtilitiesRoom.remove(choice);
	        System.out.println("Vous avez choisi : " + selectedUtility.toString());
	        return selectedUtility;
	    }
	}


	
	/**
	 * Method to add a utility to the survivor's bag.
	 * @param includedUtility The utility to be added to the survivor's bag.
	 */
	public void addBag(Utilities includedUtility) {
		this.bag.add(includedUtility);	
		}
	
	
	public int getXp() {
		return xp;
	}

	public void setXp(int xp) {
		this.xp = xp;
	}
	public void addXp(int xp) {
		this.xp += xp;
	}

	/**
	 * Method to retrieve the survivor's bag.
	 * @return The bag containing utilities carried by the survivor.
	 */
	public ArrayList<Utilities> getBag(){
		return this.bag;
	}
	
	public int getHp() {
		return this.hp;
	}
	
	public String getRoleString() {
		String res="";
		for (Role role2 : roles) {
            switch (role2) {
                case HEALER:
                	res += "Soigneur ";
                    break;
                case LUCKY:
                    res += "lucky ";
                    break;
                case FIGHTER:
                    res += "combattant ";
                    break;
                case SCOUT:
                    res += "éclaireur ";
                    break;
                default :
                	res += "/!\\";
            }
         }
		return res;
	}

	public String toString() {
		return getRoleString() + ", coordonnées du survivant : " + coord.x + " / " + coord.y;
	}
}
