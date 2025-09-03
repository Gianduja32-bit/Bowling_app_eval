import java.util.Scanner;

public class BowlingApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean jouerEncore = true;
        
        while (jouerEncore) {
            System.out.println("\n=== Nouvelle Partie de Bowling ===");
            
            Game game = new Game();
            game.start();
            
            while (!game.isFinished()) {
                System.out.println("\n=== Frame " + (game.getCurrentFrameIndex() + 1) + " ===");
                System.out.print("Nombre de quilles tombées (0-10) : ");
                
                try {
                    String input = scanner.nextLine().trim();
                    int pins = Integer.parseInt(input);
                    game.roll(pins);
                } catch (NumberFormatException e) {
                    System.out.println("Erreur : Veuillez entrer un nombre valide entre 0 et 10");
                } catch (IllegalArgumentException e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
            
            System.out.println("\n=== Partie terminée ===");
            System.out.println("Score final : " + game.getTotalScore());
            
            // Demander si le joueur veut rejouer
            System.out.print("\nVoulez-vous faire une autre partie ? (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            jouerEncore = reponse.equals("o") || reponse.equals("oui");
        }
        
        System.out.println("\nMerci d'avoir joué ! À bientôt !");
        scanner.close();
    }
}
