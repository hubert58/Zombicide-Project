package Utilities;

public class Phial extends HealSingle{
    private int nbPoint; //nb of healed point

    public Phial(){
        super();
        this.nbPoint = 1;
    }

    // getter pour nbPoint
    public int getNbPoint() {
        return this.nbPoint;
    }
    public void use() {
    	
    }
    
    public String toString() {
    	return "Phial";
    }
}