package Utilities;

public class Medikit extends HealArea{
    private int nbPoint;//nb of healed point
    private int area;//area in which the heal is reaching

    public Medikit() {
        super();
        this.nbPoint = 1;
        this.area = 4;
    }

    // getter pour nbPoint
    public int getNbPoint() {
        return this.nbPoint;
    }
    
    public int getArea() {
    	return this.area;
    }
    public void use() {
    	
    }

}
