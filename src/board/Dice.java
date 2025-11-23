package board;
import java.util.concurrent.ThreadLocalRandom;
/**
 * Dice class
 */
public class Dice {
	
	public static int throwDice(){
		return ThreadLocalRandom.current().nextInt(1, 7);
	}
	
	public static boolean isDiceCorrect(int seuil,int nbDiceThrow) {
		int sum = 0;
		for(int i = 0;i<nbDiceThrow; i++) {
			sum += ThreadLocalRandom.current().nextInt(1, 7);
		}
		return sum >= seuil;
	}
}
