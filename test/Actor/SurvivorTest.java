package Actor;
import static org.junit.jupiter.api.Assertions.*;
import java.util.EnumSet;

import javax.swing.text.Utilities;
import org.junit.jupiter.api.Test;
import board.Board;
import Weapons.Axe;
import Weapons.Pistol;
import Weapons.Weapons;


public class SurvivorTest {

    @Test
    public void testSurvivorInitialization() {
        new Board(10);

        // Création d'une arme pour le survivant
        Weapons axe = new Axe();

        // Création d'un survivant avec le rôle de combattant
        EnumSet<Survivor.Role> roles = EnumSet.of(Survivor.Role.FIGHTER);
        Survivor survivor = new Survivor("Fighter", roles);

        // Initialisation de l'arme pour le survivant
        survivor.setWeapon(axe);

        // Vérification des valeurs initiales
        assertEquals(5, survivor.getHp(), "HP du survivant incorrect");
        assertEquals(axe, survivor.getWeapon(), "Arme du survivant incorrecte");
    }
    
    @Test
    public void testGetRoleString() {
        Survivor survivor = new Survivor("Lucky", EnumSet.of(Survivor.Role.LUCKY));
        String roleString = survivor.getRoleString();
        assertNotNull(roleString);
        assertEquals("lucky ", roleString);
    }
    
    /*@Test
    public void testSetUtilities() {
        Survivor survivor = new Survivor("Scout", EnumSet.of(Survivor.Role.SCOUT));
        Utilities utility = new Utilities(); // Créez une instance de Utilities en utilisant le constructeur par défaut
        survivor.setUtilities(utility);
        assertEquals(utility, survivor.getUtility());
    }*/
    
    @Test
    public void testSwapWeapon() {
        Survivor survivor = new Survivor("Healer", EnumSet.of(Survivor.Role.HEALER));
        Weapons weapon = new Pistol();
        survivor.swapWeapon(weapon);
        assertEquals(weapon, survivor.getWeapon());
    }
    
    
    public void testAddBag() {
        // Création d'un survivant avec le rôle de SCOUT
        Survivor survivor = new Survivor("Scout", EnumSet.of(Survivor.Role.SCOUT));
        
        // Créez une utilité pour le test
        Utilities utility = new Utilities(); 
        
        // Ajouter l'utilité au sac du survivant
        survivor.addBag(utility);
        
        // Vérifier si l'utilité a été correctement ajoutée au sac
        assertEquals(1, survivor.getBag().size());
        assertEquals(utility, survivor.getBag().get(0));
    }
    
    
    
}


	