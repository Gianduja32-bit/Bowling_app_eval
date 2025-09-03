import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
    private final List<Frame> frames = new ArrayList<>();
    private int currentFrameIndex = 0;
    private boolean isGameFinished = false;
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        for (int i = 0; i < 10; i++) {
            frames.add(new Frame());
        }
        System.out.println("Nouvelle partie de bowling démarrée !");
    }

    public void roll(int pins) {
        if (isGameFinished) {
            System.out.println("La partie est déjà terminée !");
            return;
        }

        Frame currentFrame = frames.get(currentFrameIndex);
        try {
            Roll roll = new Roll(pins);
            currentFrame.addRoll(roll);
            
            if (currentFrame.isComplete()) {
                currentFrameIndex++;
                if (currentFrameIndex >= frames.size()) {
                    isGameFinished = true;
                    System.out.println("Partie terminée !");
                }
            }
            
            displayScore();
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    public int getCurrentFrameIndex() {
        return currentFrameIndex;
    }
    
    public boolean isFinished() {
        return isGameFinished;
    }

    public int getTotalScore() {
        return frames.stream()
                    .limit(currentFrameIndex + 1)
                    .mapToInt(Frame::getScore)
                    .sum();
    }

    public void displayScore() {
        // Afficher les lancers
        System.out.print("Lancers:   ");
        for (int i = 0; i <= currentFrameIndex && i < frames.size(); i++) {
            System.out.print(frames.get(i).displayFrame() + " ");
        }
        System.out.println();

        // Afficher les scores cumulés
        System.out.print("Scores:    ");
        int runningTotal = 0;
        for (int i = 0; i <= currentFrameIndex && i < frames.size(); i++) {
            runningTotal += frames.get(i).getScore();
            System.out.print(String.format("| %-3d", runningTotal));
        }
        System.out.println("|");
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.start();
        
        while (!game.isFinished()) {
            System.out.print("Entrez le nombre de quilles tombées (0-9): ");
            try {
                int pins = Integer.parseInt(game.scanner.nextLine().trim());
                game.roll(pins);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide entre 0 et 9");
            }
        }
        
        System.out.println("Score final: " + game.getTotalScore());
    }
}
