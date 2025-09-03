import java.util.ArrayList;
import java.util.List;

public class Frame {
    private final List<Roll> rolls = new ArrayList<>();
    private static final int MAX_ROLLS = 2;

    public void addRoll(Roll roll) {
        if (isComplete()) {
            throw new IllegalStateException("Cette frame est déjà complète");
        }
        
        // Si c'est le premier lancer et qu'on fait un strike, on ajoute un deuxième lancer vide (0)
        if (rolls.isEmpty() && roll.getPins() == 10) {
            rolls.add(roll);
            // Ajouter un deuxième lancer vide pour compléter la frame
            rolls.add(new Roll(0));
        } 
        // Si c'est le deuxième lancer et que la somme dépasse 10 (sans strike)
        else if (rolls.size() == 1 && rolls.get(0).getPins() + roll.getPins() > 10) {
            throw new IllegalArgumentException("La somme des quilles ne peut pas dépasser 10 dans une frame");
        }
        else {
            rolls.add(roll);
        }
    }

    public boolean isComplete() {
        return rolls.size() == MAX_ROLLS;
    }

    public int getScore() {
        return rolls.stream().mapToInt(Roll::getPins).sum();
    }

    public String displayFrame() {
        StringBuilder sb = new StringBuilder("|");
        for (Roll roll : rolls) {
            sb.append(" ").append(roll);
        }
        if (rolls.size() == 1) {
            sb.append("  ");
        }
        return sb.toString();
    }
}
