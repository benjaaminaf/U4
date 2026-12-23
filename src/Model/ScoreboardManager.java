package Model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

//@author Benjamin Af Forselles
public class ScoreboardManager {

    private static final int MAX_SCORES = 10;
    private static final Path FILE = Path.of("src", "ScoreBoard.txt");
    private HighScore[] highScores;
    private int nbrOfScores;

    private static class Entry {

        private final String name;
        private final int score;

        /**
         * Skapar ett resultat för en avslutad spelomgång.
         *
         * @param name spelarens kontrollerade namn utan inledande eller avslutande blanksteg
         * @param score antalet poäng som spelaren fick
         */
        private Entry(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }

    /**
     * Skapar en hanterare för spelets topplista. Filen läses först när
     * ett resultat registreras eller topplistan hämtas.
     */
    public ScoreboardManager() throws IOException {
        highScores = new HighScore[MAX_SCORES];
        nbrOfScores = 0;
        readScores();
    }


    public boolean addHighScore(Player player) throws IOException {
        if (player == null || !validName(player.getName())) {
            return false;
        }

        HighScore newScore = new HighScore(
                player.getName().strip(),
                player.getPoints()
        );


        if (nbrOfScores == MAX_SCORES &&
                newScore.getPoints() <= highScores[MAX_SCORES - 1].getPoints()) {
            return false;
        }

        HighScore[] previousScores = highScores.clone();
        int previousCount = nbrOfScores;

        if (nbrOfScores < MAX_SCORES) {
            highScores[nbrOfScores] = newScore;
            nbrOfScores++;
        } else {
            highScores[MAX_SCORES - 1] = newScore;
        }

        sortScores();

        try {
            saveScores();
        } catch (IOException e) {
            highScores = previousScores;
            nbrOfScores = previousCount;
            throw e;
        }

        return true;
    }


    public String[] getHighScores() {
        String[] result = new String[nbrOfScores];

        for (int i = 0; i < nbrOfScores; i++) {
            result[i] = (i + 1) + ". "
                    + highScores[i].getName()
                    + " - "
                    + highScores[i].getPoints();
        }
        return result;
    }

    /**
     * Kontrollerar att namnet kan sparas i ett enda fält på en rad.
     * Semikolon skiljer namnet från poängen och radbrytningar skiljer resultaten åt.
     *
     * @param name namnet som ska kontrolleras
     * @return {@code true} om namnet innehåller minst ett tecken som inte är
     *         ett blanktecken och saknar semikolon, CR och LF, annars {@code false}
     */
    private boolean validName(String name) {
        return name != null
                && !name.isBlank()
                && !name.contains(";")
                && !name.contains("\n")
                && !name.contains("\r");
    }


    private void readScores() throws IOException {

        if (Files.notExists(FILE)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(FILE)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split(";", -1);

                if (parts.length != 2 || !validName(parts[0])) {
                    throw new IOException("Invalid highscore format.");
                }

                try {
                    String name = parts[0].strip();
                    int points = Integer.parseInt(parts[1].strip());

                    HighScore score = new HighScore(name, points);

                    if (nbrOfScores < MAX_SCORES) {
                        highScores[nbrOfScores] = score;
                        nbrOfScores++;
                        sortScores();
                    } else if (points > highScores[MAX_SCORES - 1].getPoints()) {
                        highScores[MAX_SCORES - 1] = score;
                        sortScores();
                    }
                } catch (NumberFormatException e) {
                    throw new IOException("Invalid high score points.", e);
                }
            }
        }
    }


    private void sortScores() {
        for (int i = 0; i < nbrOfScores - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < nbrOfScores; j++) {
                if (highScores[j].getPoints() > highScores[maxIndex].getPoints()) {
                    maxIndex = j;
                }
            }

            HighScore highestScore = highScores[maxIndex];

            for (int j = maxIndex; j > i; j--) {
                highScores[j] = highScores [j -1];
            }
            highScores[i] = highestScore;
        }
    }


    private void saveScores() throws IOException {

        Path temp = Files.createTempFile(
                FILE.getParent(), "scores", ".tmp"
        );

        try {
            try (BufferedWriter writer = Files.newBufferedWriter(temp)) {
                for (int i = 0; i < nbrOfScores; i++) {
                    writer.write(highScores[i].getName()
                            + ";"
                            + highScores[i].getPoints());
                    writer.newLine();
                }
            }
            Files.move(temp, FILE,
                    StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
