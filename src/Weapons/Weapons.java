/**
 * The Weapons class is an abstract class that represents a weapon in the game.
 */
package Weapons;

import java.util.Scanner;

import Actor.Zombie;
import Miscellaneous.Rarity;
import board.Box;
import board.Dice;

public abstract class Weapons {
	
	protected Rarity rarity;
	
	protected String WeaponName;
    /**
     * The number of dice required to use the weapon.
     */
    protected int diceCost;

    /**
     * The brink value of the weapon, which is the minimum roll required to hit a target.
     */
    protected int brink;

    /**
     * The damage value of the weapon, which is the amount of damage inflicted on a successful hit.
     */
    protected int damage;

    /**
     * The minimum range of the weapon.
     */
    protected int rangeMin;

    /**
     * The maximum range of the weapon.
     */
    protected int rangeMax;
    
    protected float weaponNoise;
    /**
     * Constructs a new weapon with the specified attributes.
     *
     * @param diceCost  the number of dice required to use the weapon
     * @param brink     the brink value of the weapon
     * @param damage    the damage value of the weapon
     * @param rangeMin  the minimum range of the weapon
     * @param rangeMax  the maximum range of the weapon
     */
    public Weapons(int diceCost, int brink, int damage, int rangeMin, int rangeMax,float weaponNoise, String weaponName, Rarity rarity) {
		this.diceCost = diceCost;
		this.brink = brink;
		this.damage = damage;
		this.rangeMin = rangeMin;
		this.rangeMax = rangeMax;
		this.weaponNoise=weaponNoise;
		WeaponName = weaponName;
		this.rarity = rarity;
	}

	/**
     * Returns the number of dice required to use the weapon.
     *
     * @return the number of dice required to use the weapon
     */
    public int getDiceCost() {
        return this.diceCost;
    }

    /**
     * Returns the brink value of the weapon.
     *
     * @return the brink value of the weapon
     */
    public int getBrink() {
        return this.brink;
    }

    /**
     * Returns the damage value of the weapon.
     *
     * @return the damage value of the weapon
     */
    public int getDamage() {
        return this.damage;
    }

    /**
     * Returns the minimum range of the weapon.
     *
     * @return the minimum range of the weapon
     */
    public int getRangeMin() {
        return this.rangeMin;
    }

    /**
     * Returns the maximum range of the weapon.
     *
     * @return the maximum range of the weapon
     */
    public int getRangeMax() {
        return this.rangeMax;
    }
    
    public boolean useWeapon(Box currentBox) {
    	System.out.println("Voici les cibles présentes dans la pièce : ");
    	for (int i=0;i<currentBox.getListZombie().size();i++) {
    		System.out.println(i + ") " + currentBox.getListZombie().get(i).getRole());
    	}
    	System.out.println(currentBox.getListZombie().size() + ") tirez dans le vide" );
    	System.out.println((currentBox.getListZombie().size() + 1) + ") rangez l'arme" );
    	int reponse =-1;
    	Scanner scanner = new Scanner(System.in);
    	reponse = scanner.nextInt();
    	while(reponse<0 || reponse >=currentBox.getListZombie().size() + 2) {
    		System.out.println("Choix incorrect, veuillez rentrer un chiffre affiché dans la liste ci-dessus");
    		scanner = new Scanner(System.in);
    		reponse = scanner.nextInt();
    	}
    	if(reponse >=currentBox.getListZombie().size()) {
    		if(reponse == currentBox.getListZombie().size()+1) {
    			System.out.println("Survivant range son arme");
    			return false;
    		}
    		else {
    			currentBox.addNoise(weaponNoise);
    			System.out.println("Survivant tire dans le vide");
    		}
    	}
    	else {
    		if(Dice.isDiceCorrect(brink, diceCost)) {
    			currentBox.getListZombie().get(reponse).changeHp(-damage);
    			if(currentBox.getListZombie().get(reponse).getHp()<=0) {
    				currentBox.getListZombie().remove(reponse);
    				return true;
    			}
    		}
    		else {
    			System.out.println("Le coup a raté");
    		}
    		currentBox.addNoise(weaponNoise);
    	}
    	return false;
    }
    
    public String toString() {
    	return "weapon name : " + WeaponName;
    }
}