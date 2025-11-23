package board;
import org.junit.Test;
import static org.junit.Assert.*;
import board.*;
import board.Board.StreetLineData;
public class BoardTest {
    
    @Test
    public void testPrintBoard() {
        // Créer un plateau de jeu de taille 5x5 pour les tests
        Board board = new Board(5);
        
        // Vérifier que la représentation du plateau de jeu n'est pas vide
        String boardRepresentation = board.printBoard();
        assertNotNull(boardRepresentation);
        assertFalse(boardRepresentation.isEmpty());
        
        // Vérifier que la représentation du plateau de jeu contient des caractères spécifiques
        assertTrue(boardRepresentation.contains("║")); // Vérifier la présence de murs
        assertTrue(boardRepresentation.contains("═")); // Vérifier la présence de rues
        assertTrue(boardRepresentation.contains(" ")); // Vérifier la présence de salles
        
        // Afficher la représentation du plateau de jeu
        System.out.println("Board Representation:");
        System.out.println(boardRepresentation);
    }
    
    @Test
    public void testMakeSecondaryStreet() {
        // Créer un plateau de jeu de taille 5x5 pour les tests
        Board board = new Board(5);
        
        // Appeler la méthode makeSecondaryStreet pour créer une nouvelle rue
        board.makeSecondaryStreet();
        
        // Vérifier si une nouvelle rue a été ajoutée au plateau
        boolean streetAdded = false;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (board.getBoxAt(new Vector2(i, j)) instanceof Street) {
                    streetAdded = true;
                    break;
                }
            }
            if (streetAdded) {
                break;
            }
        }
        
        // Vérifier si une nouvelle rue a été ajoutée
        assertTrue("A new street should be added to the board", streetAdded);
    }
    
    /**@Test
    public void testGetBoxAt() {
        // Créer un plateau de jeu de taille 5x5 pour les tests
        Board board = new Board(5);
        
        // Vérifier que la méthode retourne la boîte correcte pour différentes coordonnées
        
        // Vérifier pour une coordonnée valide
        Vector2 validCoord = new Vector2(2, 3);
        Box box = board.getBoxAt(validCoord);
        assertNotNull(box); // La boîte ne doit pas être nulle
        assertTrue(box instanceof Room); // La boîte doit être une salle car le plateau est initialisé avec des salles
        
        // Vérifier pour une coordonnée invalide (en dehors des limites du plateau)
        Vector2 invalidCoord = new Vector2(-1, 0);
        Box invalidBox = board.getBoxAt(invalidCoord);
        assertNull(invalidBox); // La boîte doit être nulle car la coordonnée est en dehors des limites du plateau
    }**/
    
    @Test
    public void testNSgetBoxAt() {
        // Créer un plateau de jeu de taille 5x5 pour les tests
        Board board = new Board(5);
        
        // Vérifier que la méthode retourne null pour des coordonnées hors limites
        assertNull(board.NSgetBoxAt(new Vector2(-1, -1))); // Coordonnées négatives
        assertNull(board.NSgetBoxAt(new Vector2(6, 6))); // Coordonnées hors limite supérieure
        
        // Vérifier que la méthode retourne une boîte pour des coordonnées valides
        assertNotNull(board.NSgetBoxAt(new Vector2(0, 0))); // Coin supérieur gauche
        assertNotNull(board.NSgetBoxAt(new Vector2(4, 4))); // Coin inférieur droit
        assertNotNull(board.NSgetBoxAt(new Vector2(2, 3))); // Coordonnées aléatoires à l'intérieur du plateau
    }
    
    /**@Test
    public void testSpawnZombiesOnManholeCovers() {
        // Créer un plateau de jeu de taille 5x5 pour les tests
        Board board = new Board(5);
        
        // Créer une rue avec un regard de chaussée et l'ajouter au plateau
        Street manholeCoverStreet = new Street(new Vector2(2, 2));
        manholeCoverStreet.addManholeCover();
        board.addStreet(manholeCoverStreet);
        
        // Appeler la méthode spawnZombiesOnManholeCovers
        board.spawnZombiesOnManholeCovers();
        
        // Vérifier si des zombies ont été créés sur le regard de chaussée
        assertTrue(manholeCoverStreet.getZombieCount() > 0);
    }**/
    
    
    /**@Test
    public void testCreateStreet() {
        // Créer un plateau de jeu de taille 5x5 pour les tests
        Board board = new Board(5);
        
        // Créer des données de ligne de rue pour une rue horizontale
        StreetLineData horizontalStreetData = new StreetLineData(new Vector2(1, 2), new Vector2(3, 2));
        
        // Ajouter la rue au plateau de jeu
        board.createStreet(horizontalStreetData);
        
        // Vérifier que la rue a été créée correctement sur le plateau de jeu
        for (int i = horizontalStreetData.startPoint.x; i < horizontalStreetData.endPoint.x; i++) {
            assertTrue(board.getBoxAt(new Vector2(i, horizontalStreetData.startPoint.y)) instanceof Street);
        }
        
        // Créer des données de ligne de rue pour une rue verticale
        StreetLineData verticalStreetData = new StreetLineData(new Vector2(2, 1), new Vector2(2, 3));
        
        // Ajouter la rue au plateau de jeu
        board.createStreet(verticalStreetData);
        
        // Vérifier que la rue a été créée correctement sur le plateau de jeu
        for (int i = verticalStreetData.startPoint.y; i < verticalStreetData.endPoint.y; i++) {
            assertTrue(board.getBoxAt(new Vector2(verticalStreetData.startPoint.x, i)) instanceof Street);
        }
    }**/
    
    /**@Test
    public void testCreateStreetIsMain() {
        // Créer un plateau de jeu de taille 5x5 pour les tests
        Board board = new Board(5);
        
        // Créer des données de ligne de rue pour une rue horizontale principale
        StreetLineData horizontalMainStreetData = new StreetLineData(new Vector2(1, 2), new Vector2(3, 2));
        
        // Ajouter la rue principale au plateau de jeu
        board.createStreetisMain(horizontalMainStreetData);
        
        // Vérifier que la rue principale a été créée correctement sur le plateau de jeu
        for (int i = horizontalMainStreetData.startPoint.x; i < horizontalMainStreetData.endPoint.x; i++) {
            Box box = board.getBoxAt(new Vector2(i, horizontalMainStreetData.startPoint.y));
            assertTrue(box instanceof Street);
            if (i == horizontalMainStreetData.startPoint.x || i == horizontalMainStreetData.endPoint.x - 1) {
                assertTrue(((Street) box).isMainStreet());
            } else {
                assertFalse(((Street) box).isMainStreet());
            }
        }
        
        // Créer des données de ligne de rue pour une rue verticale principale
        StreetLineData verticalMainStreetData = new StreetLineData(new Vector2(2, 1), new Vector2(2, 3));
        
        // Ajouter la rue principale au plateau de jeu
        board.createStreetisMain(verticalMainStreetData);
        
        // Vérifier que la rue principale a été créée correctement sur le plateau de jeu
        for (int i = verticalMainStreetData.startPoint.y; i < verticalMainStreetData.endPoint.y; i++) {
            Box box = board.getBoxAt(new Vector2(verticalMainStreetData.startPoint.x, i));
            assertTrue(box instanceof Street);
            if (i == verticalMainStreetData.startPoint.y || i == verticalMainStreetData.endPoint.y - 1) {
                assertTrue(((Street) box).isMainStreet());
            } else {
                assertFalse(((Street) box).isMainStreet());
            }
        }
    }**/
    
    /**
     * Checks if there is no street at the specified coordinate.
     * @param coord the coordinate to check
     * @param startIndex the starting index of the new street
     * @param vertical true if the new street is vertical, false otherwise
     * @return true if there is no street at the specified coordinate, false otherwise
     */
   /** public boolean noStreetAt(int coord, int startIndex, boolean vertical) {
        boolean res = true;

        for (StreetLineData sld : Board.getStreetList()) {
            if (sld.isVertical() && vertical && (Math.abs(sld.startPoint.y - coord) < 3)) {
                res = false;
            } else if (!sld.isVertical() && !vertical && ((Math.abs(sld.startPoint.x - coord) < 3))) {
                res = false;
            }
        }

        return res;
    }**/
    






}
