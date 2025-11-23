package board; // Le package dans lequel se trouve la classe

import org.junit.jupiter.api.Test; // Importation de l'annotation @Test de JUnit
import static org.junit.jupiter.api.Assertions.*; // Importation des méthodes statiques de la classe Assertions de JUnit

public class diceTest { // Déclaration de la classe de test diceTest

    @Test // Annotation indiquant que la méthode suivante est un test unitaire
    public void testThrowDice() { // Déclaration de la méthode de test testThrowDice
        for (int i = 0; i < 1000; i++) { // Boucle exécutée 1000 fois
            int result = Dice.throwDice(); // Appel de la méthode throwDice de la classe Dice et stockage du résultat dans la variable result
            assertTrue(result >= 1 && result <= 6, "Le résultat doit être entre 1 et 6"); // Vérification que le résultat est bien compris entre 1 et 6 (inclus)
        }
    }
}
