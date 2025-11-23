package board;
import java.util.EnumSet;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.awt.event.*;
import javax.swing.*;
import javax.sound.sampled.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.io.*;

import Actor.*;
import Actor.Survivor.Role;
import Utilities.*;
import Weapons.*;

public class Main {
    public static void main(String[] args) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
    	Scanner scanner = new Scanner(System.in);
    	/*
    	//music
    	 //URL file = new URL("file:./flyby1.wav");
        //URL file = new URL("file:c:/users/netro/java/flyby1.wav");
        URL file = new URL("https://www.wavsource.com/snds_2020-10-01_3728627494378403/sfx/air_raid.wav");

        AudioInputStream ais = AudioSystem.getAudioInputStream(file);
        Clip clip = AudioSystem.getClip();
        clip.open(ais);

        JButton button = new JButton("Play Clip");
        button.addActionListener( new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                clip.setFramePosition(0);
                clip.start();
            }
        });

        JOptionPane.showMessageDialog(null, button);
        //fin music
    	*/
    	System.out.println("\r\n"
        		+ "                     _____                _     _      _     _                   \r\n"
        		+ "                    / _  / ___  _ __ ___ | |__ (_) ___(_) __| | ___              \r\n"
        		+ "                    \\// / / _ \\| '_ ` _ \\| '_ \\| |/ __| |/ _` |/ _ \\             \r\n"
        		+ "                     / //\\ (_) | | | | | | |_) | | (__| | (_| |  __/             \r\n"
        		+ "                    /____/\\___/|_| |_| |_|_.__/|_|\\___|_|\\__,_|\\___|             \r\n"
        		+ "                                                                                 \r\n"
        		+ "                            ___           _           _                          \r\n"
        		+ "                           / _ \\_ __ ___ (_) ___  ___| |_                        \r\n"
        		+ "                          / /_)/ '__/ _ \\| |/ _ \\/ __| __|                       \r\n"
        		+ "                         / ___/| | | (_) | |  __/ (__| |_                        \r\n"
        		+ "                         \\/    |_|  \\___// |\\___|\\___|\\__|                       \r\n"
        		+ "                                       |__/                                      \r\n"
        		+ "   ___                     _   _                          _   _                  \r\n"
        		+ "  / _ \\_ __ ___  ___ ___  / | | |_ ___     ___ ___  _ __ | |_(_)_ __  _   _  ___ \r\n"
        		+ " / /_)/ '__/ _ \\/ __/ __| | | | __/ _ \\   / __/ _ \\| '_ \\| __| | '_ \\| | | |/ _ \\\r\n"
        		+ "/ ___/| | |  __/\\__ \\__ \\ | | | || (_) | | (_| (_) | | | | |_| | | | | |_| |  __/\r\n"
        		+ "\\/    |_|  \\___||___/___/ |_|  \\__\\___/   \\___\\___/|_| |_|\\__|_|_| |_|\\__,_|\\___|\r\n"
        		+ "                                                                                 \r\n"
        		+ "");
    	int continue1 = scanner.nextInt();
    	if (continue1 !=1) return;
    		
    	System.out.print("Entrez la taille du tableau : ");
    	int size = scanner.nextInt();
    	Board board = new Board(size); // Crée un plateau de taille par défaut (5x5) il faut entrer -1 pour le tableau d'entraînement
        System.out.println(board.printBoard()); // Affiche le plateau
        
        
        //Création du survivant 1
        Survivor survivor1 = new Survivor("Alex le soigneur", EnumSet.of(Role.HEALER));
        survivor1.setUtilities(new MasterKey());
        survivor1.addBag(new Map());
        survivor1.setCoord(board.crossingCoordMain);
        survivor1.setWeapon(new Pistol());
        board.NSgetBoxAt(board.crossingCoordMain).setListSurvivor(survivor1, true);
        
      //Création du survivant 2
        Survivor survivor2 = new Survivor("Richard le chanceux", EnumSet.of(Role.LUCKY));
        survivor2.setUtilities(new Phial());
        survivor2.setWeapon(new Axe());
        survivor2.addBag(new Map());
        survivor2.setCoord(board.crossingCoordMain);
        board.NSgetBoxAt(board.crossingCoordMain).setListSurvivor(survivor2, true);
        
      //Création du survivant 3
        Survivor survivor3 = new Survivor("Louis le combattant", EnumSet.of(Role.FIGHTER));
        survivor3.setUtilities(new Phial());
        survivor3.addBag(new Map());
        survivor3.setCoord(board.crossingCoordMain);
        board.NSgetBoxAt(board.crossingCoordMain).setListSurvivor(survivor3, true);
        
      //Création du survivant 4
        Survivor survivor4 = new Survivor("Jean le fouineur", EnumSet.of(Role.SCOUT));
        survivor4.setUtilities(new Phial());
        survivor4.addBag(new Map());
        survivor4.setCoord(board.crossingCoordMain);
        board.NSgetBoxAt(board.crossingCoordMain).setListSurvivor(survivor4, true);
        //génération aléatoire bruit à modifier
        for(int i=0;i<board.sizeBoard;i++) {
    		for(int j=0;j<board.sizeBoard;j++) {
    			board.getBoxAt(new Vector2(i,j)).setNoise(ThreadLocalRandom.current().nextFloat(1, 7));
	    	}
    	}
        
        
        //gameplay
        
        while(survivor1.getHp()>0|| survivor2.getHp()>0 ||survivor3.getHp()>0||survivor4.getHp()>0) {
        	if(survivor1.getHp()>0) doSurvivorStuff(board,survivor1);
        	if(survivor2.getHp()>0) doSurvivorStuff(board,survivor2);
        	if(survivor3.getHp()>0) doSurvivorStuff(board,survivor3);
        	if(survivor4.getHp()>0) doSurvivorStuff(board,survivor4);
        	Box tmpNoisiest = board.getBoxAt(new Vector2(0,0));
        	Vector2 coordNoisiest = new Vector2(0,0);
        	for(int i=0;i<board.sizeBoard;i++) {
        		for(int j=0;j<board.sizeBoard;j++) {
    	    		if(tmpNoisiest.getNoise()<board.getBoxAt(new Vector2(i,j)).getNoise()) {
    	    			tmpNoisiest = board.getBoxAt(new Vector2(i,j));
    	    			coordNoisiest = new Vector2(i, j);
    	    		}
    	    	}
        	}
        	for(int i=0;i<board.sizeBoard;i++) {
        		for(int j=0;j<board.sizeBoard;j++) {
        			Box currentBox = board.getBoxAt(new Vector2(i, j));
    	    		
    	    		for(int k = 0; k <currentBox.getListZombie().size();k++) {
    	    			if(currentBox.getListZombie().get(k).think(board, coordNoisiest)) {
    	    				k--;
    	    			}
    	    		}
    	    	}
        	}
        	
        }
    }
   
    	
    private static void doSurvivorStuff(Board board,Survivor survivor) {
		board.spawnZombiesOnManholeCovers();
        System.out.println("unité controllé : "+survivor.toString());
        System.out.println(board.getBoxAt(survivor.getCoord()).toString());
        Scanner scanner = new Scanner(System.in);
    	System.out.print("Donner une direction : ");
    	String direction = scanner.next();
    	Boolean moved = false;
    	if(direction.equals("NORTH") || direction == "north") moved =survivor.tryToMoveTo(Direction.NORTH, board);
    	else if(direction.equals("SOUTH")) moved =survivor.tryToMoveTo(Direction.SOUTH, board);
    	else if(direction.equals("WEST")) moved =survivor.tryToMoveTo(Direction.WEST, board);
    	else if(direction.equals("EAST")) moved =survivor.tryToMoveTo(Direction.EAST, board);
    	else System.out.println("wrong direction: "+direction);
    	Scanner scanner3 = new Scanner(System.in);
    	System.out.print("Utiliser l'objet en main ?");
    	String utiliserObjet = scanner.next();
    	if(utiliserObjet .equals("oui")) {
    		survivor.useUtility(board);
    	}
    	scanner3 = new Scanner(System.in);
    	System.out.print("Utiliser l'arme en main ?");
    	String utiliserWeapon = scanner.next();
    	if(utiliserWeapon .equals("oui")) {
    		survivor.useWeapon(board);
    	}
    	System.out.print("Prendre un object dans la piece ?");
    	String takeObject=scanner.next();
    	if(takeObject.equals("oui")) {
    		Utilities lootedUtilities = survivor.loot(board);
    		survivor.addBag(lootedUtilities);
    	}
    	System.out.print("Prendre une arme dans la piece ?");
    	String takeWeapon=scanner.next();
    	if(takeWeapon == "oui") {
    		Weapons lootedWeapon = survivor.swapWeapon(board);
    		survivor.setWeapon(lootedWeapon);
    	}
    	if(moved) {
    		System.out.println(survivor.toString());
            System.out.println(board.getBoxAt(survivor.getCoord()).toString());
    	}
	}
}
