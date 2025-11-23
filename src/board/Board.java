package board;

import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import Utilities.Utilities;
import Utilities.*;
import Miscellaneous.Rarity;

import java.util.ArrayList;
/**
 * The Board class represents the game board. It initializes and manages the game board,
 * which consists of rooms and streets arranged in a grid. The class also provides methods to create and add
 * streets to the board, check for existing streets, and print the board.
 */
public class Board {
	/**
	 * A private inner class representing a street line data with start and end points,
	 * and a list of coordinates of the cases in the street that can potentially be used to create
	 * other streets.
	 */
	public class StreetLineData{

		/**
		 * Constructor for the StreetLineData class.
		 * @param startPoint the starting point of the street
		 * @param endPoint the ending point of the street
		 */
		public StreetLineData(Vector2 startPoint, Vector2 endPoint) {
			this.startPoint = startPoint;
			this.endPoint = endPoint;
		}
		public Vector2 startPoint;
		public Vector2 endPoint;
		public ArrayList<Vector2> streetStack = new ArrayList<Vector2>();

		/**
		 * Checks if the street is vertical or not.
		 * @return true if the street is vertical, false otherwise
		 */
		public boolean isVertical(){
			return startPoint.y == endPoint.y;
		}
	}
    public static int sizeBoard;
    private  Box[][] boardTable;
    private Random rand = new Random();
    private ArrayList<StreetLineData> StreetList = new ArrayList<StreetLineData>();
    public  Vector2 crossingCoordMain;
    private int crossingY;
    private int crossingX;
    ArrayList<Street> manholeCovers = new ArrayList<Street>(); 

    /**
     * Constructor for the Board class.
     * @param sizeBoard the size of the game board
     */
    public Board(int sizeBoard) {
        if (sizeBoard == -1) {
            this.sizeBoard = 5;
            boardTable = new Box[this.sizeBoard][this.sizeBoard];
            for(int i = 0; i < this.sizeBoard; i++) {
                for(int j = 0; j < this.sizeBoard; j++) {
                    if (i == this.sizeBoard/2 || j == this.sizeBoard/2 ) {
                        if(i == j) boardTable[i][j] = new Street(true,new Vector2(i,j));
                        else boardTable[i][j] = new Street(false,new Vector2(i,j));
                    }
                    else boardTable[i][j] = new Room(new Vector2(i,j));
                }
            }
        } else {
            this.sizeBoard = sizeBoard;
            boardTable = new Box[this.sizeBoard][this.sizeBoard];
            fillBoard();
        }
    }

    /**
     * Fills the game board with rooms and main streets.
     */
    public void fillBoard() {
    	// Initialization of the board with rooms and 2 main streets
        for (int i = 0; i < sizeBoard; i++) {
        	for (int j = 0; j < sizeBoard; j++) {
        		boardTable[i][j] = new Room(new Vector2(i,j));
        	}
        }
        // Creation of the first main street (vertical)
        rand = new Random();
        int mainStreetStartY =rand.nextInt((sizeBoard));
        if(mainStreetStartY<=1)mainStreetStartY=2;
        else if(mainStreetStartY>=sizeBoard-2)mainStreetStartY=sizeBoard-3;
        StreetLineData sldMainStreet = new StreetLineData(new Vector2(0,mainStreetStartY),new Vector2(sizeBoard,mainStreetStartY));
        createStreetisMain(sldMainStreet);
        // Creation of the second main street (horizontal)
        rand = new Random();
        int mainStreetStartX = rand.nextInt(sizeBoard);
        if(mainStreetStartX<=1)mainStreetStartX=2;
        else if(mainStreetStartX>=sizeBoard-2)mainStreetStartX=sizeBoard-3;
        StreetLineData sldMainStreet2 = new StreetLineData(new Vector2(mainStreetStartX,0),new Vector2(mainStreetStartX,sizeBoard));
        createStreetisMain(sldMainStreet2);
        // Adding the 2 main streets to the list
        StreetList.add(sldMainStreet);
        StreetList.add(sldMainStreet2);

       
        
        // Creation of the rest of Streets
        for(int i = 0 ; i < 50 ; i++)makeSecondaryStreet();
        
        
        // Instantiation zombies
        for(int i = 0; i < this.sizeBoard; i++) {
            for(int j = 0; j < this.sizeBoard; j++) {
            	char letter = boardTable[i][j].showLayer(1)[1];
                if (letter == 'R'/*boardTable[i][j] instanceof Room */) {
                	Room tmpRoom = (Room)boardTable[i][j];
                	tmpRoom.constructeurComplementaire();
                }
            }
        }
        
        //Deposer utilities
        ArrayList<Utilities> poolU = instantiationUtilities();
        //int generationCount_map = sizeBoard/10>=1 ? sizeBoard/10 : 1;
        int generationCount_map = sizeBoard/5>=1 ? sizeBoard/5 : 1;
        for(int i = 0; i < generationCount_map; i++) {
            poolU.add(new Map());
        }
        
        int generationCount_MasterKey = sizeBoard/10>=1 ? sizeBoard/10 : 1;
        for(int i = 0; i < generationCount_MasterKey; i++) {
            poolU.add(new MasterKey());
        }
        
        int generationCount_Medikit = sizeBoard/10>=1 ? sizeBoard/10 : 1;
        for(int i = 0; i < generationCount_Medikit; i++) {
            poolU.add(new Medikit());
        }
        
        int generationCount_Phial = 1000;//sizeBoard/10>=1 ? sizeBoard/10 : 1;
        for(int i = 0; i < generationCount_Phial; i++) {
            poolU.add(new Phial());
        }
        
        int utilitiesToSpawn = poolU.size()/2;
        for(int i = 0; i < utilitiesToSpawn; i++){
        	if (poolU.size()<=0) break;
    	    int coordX = ThreadLocalRandom.current().nextInt(0, sizeBoard);
    	    int coordY = ThreadLocalRandom.current().nextInt(0, sizeBoard);
    	    if(boardTable[coordX][coordY] instanceof Room) {
    	    	int itemsToPop = ThreadLocalRandom.current().nextInt(0, 3);
    	    	//if(true) check is element encore pr"sent dans poolU
    	    	for(int j = 0; j < itemsToPop; j++) {
    	    		int itemPoolIndex = ThreadLocalRandom.current().nextInt(0, poolU.size());
    	    		boardTable[coordX][coordY].setListUtilities(poolU.get(itemPoolIndex) , true);
    	    		poolU.remove(itemPoolIndex);
    	    	}
    	    }
        }
    }

    /**
     * Creates a secondary street on the game board.
     */
    public void makeSecondaryStreet() {
    	// Picks a random street from the StreetList and selects a starting point for the new street
    	rand = new Random();
	    int tmprand = rand.nextInt(StreetList.size());
	    StreetLineData sdlSource = StreetList.get(tmprand);
	    // Repicks a street from the StreetList until the streetStack of the picked street is not empty
	    while(sdlSource.streetStack.size()<=0) {
	    	tmprand = rand.nextInt(StreetList.size());
		    sdlSource = StreetList.get(tmprand);
	    }
	    StreetLineData newStreet;
	    if(sdlSource.isVertical()) {// Creation of a vertical line
	    	rand = new Random();
		    tmprand = rand.nextInt(sdlSource.streetStack.size());

		    if(Math.random()>0.5) { // Start at 0 end at coord picked
		    	if(!noStreetAt(sdlSource.streetStack.get(tmprand).x , 0,false))return;
		    	newStreet = new StreetLineData(sdlSource.streetStack.get(tmprand), new Vector2(sdlSource.streetStack.get(tmprand).x, sizeBoard));
		    }
		    else {// Start at coord picked end at sizeboard
		    	if(!noStreetAt(sdlSource.streetStack.get(tmprand).x , sdlSource.streetStack.get(tmprand).x,false))return;
		    	newStreet = new StreetLineData( new Vector2(sdlSource.streetStack.get(tmprand).x, 0),sdlSource.streetStack.get(tmprand));
		    }

	    }else {// Creation of a horizontal line
	    	rand = new Random();
		    tmprand = rand.nextInt(sdlSource.streetStack.size());
		    if(Math.random()>0.5) {// Start at coord picked end at sizeboard
			    if(!noStreetAt(sdlSource.streetStack.get(tmprand).y ,sdlSource.streetStack.get(tmprand).y, true))return;
		    	newStreet = new StreetLineData(sdlSource.streetStack.get(tmprand), new Vector2(sizeBoard,sdlSource.streetStack.get(tmprand).y));
		    }
		    else {// Start at 0 end at coord picked
			    if(!noStreetAt(sdlSource.streetStack.get(tmprand).y ,0, true))return;
		    	newStreet = new StreetLineData(new Vector2(0,sdlSource.streetStack.get(tmprand).y),sdlSource.streetStack.get(tmprand));
		    }
	    }
	    createStreet(newStreet);
	    //System.out.println(printBoard());
	    StreetList.add(newStreet);
    }

    /**
     * Checks if there is no street at the specified coordinate.
     * @param coord the coordinate to check
     * @param startIndex the starting index of the new street
     * @param vertical true if the new street is vertical, false otherwise
     * @return true if there is no street at the specified coordinate, false otherwise
     */
    public boolean noStreetAt(int coord,int startIndex, boolean vertical) {
    	boolean res = true;

    	for(StreetLineData sld : StreetList){
    		//if(sld.isVertical() && horizontal && ((Math.abs(sld.startPoint.y - coord)<3)&&(sld.endPoint.x>startIndex && ))) {
    		if(sld.isVertical() && vertical && (Math.abs(sld.startPoint.y - coord)<3)) {
    	    	//System.out.println("HORIZONTAL: Street already exist at "+ sld.startPoint.y + "(Y) and trying to create at "+coord + ". Line end at "+sld.endPoint.x+ " and new line start at "+startIndex );
    			res = false;
    		}
    		//else if(!sld.isVertical() && !horizontal && ((Math.abs(sld.startPoint.x - coord)<3)&&sld.endPoint.y>startIndex)) {
    		else if(!sld.isVertical() && !vertical && ((Math.abs(sld.startPoint.x - coord)<3))) {
    			res = false;
    	    	//System.out.println("VERTICAL: Street already exist at "+ sld.startPoint.x + "(X) and trying to create at "+coord+ ". Line end at "+sld.endPoint.y+ " and new line start at "+startIndex );
    		}
    	}
    	/*if(res) {
    		if(vertical) {
    			System.out.println("Valid horizontale: creating street at "+ coord+" starting at " + startIndex);
    		}
    		else {
    			System.out.println("Valid verticale: creating street at "+ coord+" starting at " + startIndex);

    		}
    	}*/

    	return res;
    }

    /**
     * Creates a main street on the game board.
     * @param data the street line data for the main street
     */
    public void createStreetisMain(StreetLineData data) {
    	int viableStackH = 0;
    	int viableStackV = 0;
    	if(data.isVertical()) {
    		for (int i = data.startPoint.x; i < data.endPoint.x; i++) {
    			if (i== data.startPoint.x || i == data.endPoint.x -1) {
    				boardTable[i][data.startPoint.y] = new Street(true,new Vector2(i,data.startPoint.y));
    				manholeCovers.add((Street)boardTable[i][data.startPoint.y]);
    			}
    			else boardTable[i][data.startPoint.y] = new Street(false,new Vector2(i,data.startPoint.y));
    			if(i<=sizeBoard-3 && i>=2 && data.startPoint.y>=2 && data.startPoint.y<=sizeBoard-3) {
    				data.streetStack.add(new Vector2(i,data.startPoint.y));
    				viableStackH++;
    			}else {
    				//System.out.println("Point "+ i +" , "+data.startPoint.y+" is not valid");
    			}
    		}
    		crossingY=data.startPoint.y;
    	}
    	else {
    		for (int i = data.startPoint.y; i < data.endPoint.y; i++) {
    			if (i== data.startPoint.y || i == data.endPoint.y -1) {
    				boardTable[data.startPoint.x][i] = new Street(true,new Vector2(data.startPoint.x, i));
    				manholeCovers.add((Street)boardTable[data.startPoint.x][i]);
    			}
    			else boardTable[data.startPoint.x][i] = new Street(false,new Vector2(data.startPoint.x, i));
    			if(i<=sizeBoard-3 && i>=2 && data.startPoint.x >=2 && data.startPoint.x<=sizeBoard-3) {
    				data.streetStack.add(new Vector2(data.startPoint.x,i));
    				viableStackV++;
    			}else {
    				//System.out.println("Point "+ data.startPoint.x +" , "+i+" is not valid");
    			}
    		}
    		crossingX=data.startPoint.x;
    		crossingCoordMain = new Vector2(crossingX,crossingY);
    	}
    	//System.out.println("Viable stack H = "+ viableStackH);
    	//System.out.println("Viable stack V = "+ viableStackV);

    }

    /**
     * Creates a street on the game board.
     * @param data the street line data for the street
     */
    public void createStreet(StreetLineData data) {
    	int viableStackH = 0;
    	int viableStackV = 0;
    	if(data.isVertical()) {
    		for (int i = data.startPoint.x; i < data.endPoint.x; i++) {
    			boardTable[i][data.startPoint.y] = new Street(false,new Vector2(i,data.startPoint.y));
    			if(i<=sizeBoard-3 && i>=2 && data.startPoint.y>=2 && data.startPoint.y<=sizeBoard-3) {
    				data.streetStack.add(new Vector2(i,data.startPoint.y));
    				viableStackH++;
    			}else {
    				//System.out.println("Point "+ i +" , "+data.startPoint.y+" is not valid");
    			}
    		}
    	}
    	else {
    		for (int i = data.startPoint.y; i < data.endPoint.y; i++) {
    			boardTable[data.startPoint.x][i] = new Street(false,new Vector2(data.startPoint.x, i));
    			if(i<=sizeBoard-3 && i>=2 && data.startPoint.x >=2 && data.startPoint.x<=sizeBoard-3) {
    				data.streetStack.add(new Vector2(data.startPoint.x,i));
    				viableStackV++;
    			}else {
    				//System.out.println("Point "+ data.startPoint.x +" , "+i+" is not valid");
    			}
    		}
    	}
    	//System.out.println("Viable stack H = "+ viableStackH);
    	//System.out.println("Viable stack V = "+ viableStackV);

    }

    /**
     * Returns a string representation of the game board.
     * @return a string representation of the game board
     */
    public String printBoard() {
	    String res = "";
	    //Code for the first line
	    for (int i = 0; i < sizeBoard; i++) {
	        char[] areaLayerInfos = boardTable[i][0].showLayer(0);
	        if (i == 0) {
	        	if(boardTable[i][0].showLayer(1)[1] == 'S' || boardTable[i][0].showLayer(1)[1] == 'O') {
	        		res += areaLayerInfos[0] + "═" + areaLayerInfos[2];
	        	}
	        	else {
	        		res += areaLayerInfos[0] + "" + areaLayerInfos[1] + "" + areaLayerInfos[2];
	        	}
	        }
	        else {
	        	if (boardTable[i][0].showLayer(1)[1] == 'S' || boardTable[i][0].showLayer(1)[1] == 'O') {
		        	res +=  "═" + areaLayerInfos[2];
		        }
		        else res += areaLayerInfos[1] + "" + areaLayerInfos[2];
	        }
	    }
	    //code for the rest of the board
	    res += "\n";
	    // i vertical and j horizontal
	    for (int i = 0; i < sizeBoard; i++) {
	        for (int k = 0; k < 2; k++) {
	            for (int j = 0; j < sizeBoard; j++) {
	                if (k == 0) {
	                    char[] areaLayerInfos = boardTable[i][j].showLayer(1);
	                    if (j == 0) {
	                        res += "║";//areaLayerInfos[0];
	                    }
	                    res += areaLayerInfos[1];
	                    if (j == sizeBoard - 1) {
	                        res += "║";//areaLayerInfos[2];
	                    } else {
	                        // Check if there's a vertical border needed between street and room
	                        char[] nextAreaLayerInfos = boardTable[i][j+1].showLayer(1);
	                        if (((areaLayerInfos[1] == 'S' || areaLayerInfos[1] == 'O') && nextAreaLayerInfos[1] == 'R') || (areaLayerInfos[1] == 'R' && (nextAreaLayerInfos[1] == 'S' || nextAreaLayerInfos[1] == 'O'))) {
	                            res += '║';
	                            
	                        } else {
	                            res += areaLayerInfos[2];
	                        }
	                    }
	                } else {
	                	char[] areaLayerInfos = boardTable[i][j].showLayer(2);
	                    if (j == 0) {
	                        //res += areaLayerInfos[0];0
	                    	res += " ";
	                    }
	                    
	                    if (i == sizeBoard - 1) {
	                        //res += areaLayerInfos[1];
	                        if(boardTable[i][j].showLayer(1)[1] == 'S' || boardTable[i][j].showLayer(1)[1] == 'O') {
	        	        		res +=  "═" + areaLayerInfos[2];
	        	        	}
	        	        	else {
	        	        		res +=  areaLayerInfos[1] + "" + areaLayerInfos[2];
	        	        	}
	                    }
	                    else 
	                    {
	                    	//res += areaLayerInfos[0];
	                        if (boardTable[i+1][j].showLayer(0)[1] == areaLayerInfos[1]) {
	                            res += areaLayerInfos[1];
	                        } else {
	                            res += '═';

	                        }
		                    res += areaLayerInfos[2];

	                    }
	                }
	            }
	            res += "\n";
	        }
	    }
	    return res;
	}
    
    /**
     * Gets the Box at the specified coordinates.
     * @param coord the coordinates of the Box
     * @return the Box at the specified coordinates, or null if the coordinates are out of bounds
     */
    public Box getBoxAt(Vector2 coord) {
    	if(coord.x >= sizeBoard || coord.x<0 || coord.y >= sizeBoard || coord.y<0) return null;
    	return boardTable[coord.x][coord.y];
    }
    /**
     * Gets the Box at the specified coordinates, with null returned for out-of-bounds coordinates.
     * @param coord the coordinates of the Box
     * @return the Box at the specified coordinates, or null if the coordinates are out of bounds
     */
    public Box NSgetBoxAt(Vector2 coord) {
    	if(coord.x >= sizeBoard || coord.x<0 || coord.y >= sizeBoard || coord.y<0) return null;
    	return boardTable[coord.x][coord.y];
    }
    
    /**
     * Instantiates a pool of Utilities.
     * @return the pool of Utilities
     */
    private ArrayList<Utilities> instantiationUtilities() {
    	ArrayList<Utilities> pool = new ArrayList<Utilities>();
    	
    	for(int i =0; i < 5 ;i++) { //i<nb d'occurence dans la table de table de loot (moins y'en a plus c'est rare)
    		Utilities u1 = new MasterKey();
        	pool.add(u1);
    	}
    	for(int i =0; i < 5 ;i++) {
    		Utilities u2 = new InfraredGlasses();
        	pool.add(u2);
    	}
    	
    	
    	
    	return pool;
    }

	/**
	 * Spawns zombies on the manhole covers on the game board.
	 */
    public void spawnZombiesOnManholeCovers() {
    	for (Street s : manholeCovers)
    	{
    	    s.CreateZombiesManhole();
    	}
    }
}