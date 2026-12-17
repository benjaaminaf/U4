package Model;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

/**
 * Hanterar spelets topplista och sparar de 20 högsta resultaten mellan spelomgångar.
 * Varje spelomgång räknas som ett eget resultat. Samma spelare kan därför
 * förekomma flera gånger. Vid lika poäng placeras det äldre resultatet först.
 *
 * <p>Klassen läser från och skriver till {@code src/ScoreBoard.txt} i programmets
 * arbetskatalog. Filen använder UTF-8 och innehåller en rad per resultat utan
 * rubrik, exempelvis {@code Benjamin;1500}. Placeringen beräknas vid visning.</p>
 *
 * <p>Anropa {@link #addHighScore(String, int)} en gång per avslutad spelomgång.
 * Använd {@link #getHighScores()} för att visa listan utan att registrera ett
 * nytt resultat. Klassen saknar en metod för att rensa listan. Ett resultat
 * försvinner automatiskt när det hamnar utanför de 20 högsta.</p>
 *
 * @author Benjamin Af Forselles
 */
public class ScoreboardManager {
    /**
     * Anger hur många resultat som högst får sparas i topplistan.
     */
    private static final int MAX_SCORES = 20;
    /**
     * Anger resultatfilens sökväg relativt programmets arbetskatalog.
     */
    private static final Path FILE = Path.of("src", "ScoreBoard.txt");

    /**
     * Samlar namnet och poängen från en spelomgång så att de följs åt vid sortering.
     */
    private static class Entry {
        /**
         * Spelarnamnet som ska visas i topplistan.
         */
        private final String name;
        /**
         * Poängen som spelaren fick under spelomgången.
         */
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
    public ScoreboardManager() {
    }

    /**
     * Läser in topplistan och sparar det nya resultatet om det kvalificerar sig.
     * Så länge listan har färre än 20 resultat finns det plats för varje nytt
     * resultat. När listan är full måste poängen vara högre än poängen på
     * sista plats. Annars lämnas filen oförändrad.
     *
     * <p>Metoden tar bort blanksteg i början och slutet av namnet, sorterar listan
     * och sparar högst 20 resultat. Vid första sparningen skapas resultatfilen.
     * Mappen {@code src} måste redan finnas.</p>
     *
     * @param name spelarens namn, exempelvis {@code "Benjamin"}
     * @param score spelomgångens poäng, som kan vara vilket heltal som helst
     * @return {@code true} om resultatet sparades, annars {@code false} om
     *         poängen inte räckte för en plats på den fulla listan
     * @throws IllegalArgumentException om namnet är {@code null}, tomt, enbart
     *         består av blanktecken eller innehåller semikolon eller radbrytning
     * @throws IOException om listan inte kan läsas, har ogiltigt format
     *         eller inte kan sparas
     */
    public boolean addHighScore(String name, int score) throws IOException {
        if (!validName(name)) {
            throw new IllegalArgumentException("Ange ett namn utan semikolon eller radbrytningar.");
        }

        ArrayList<Entry> entries = readScores();

        // Vid lika poäng behåller den tidigare spelaren sin plats.
        if (entries.size() == MAX_SCORES && score <= entries.get(MAX_SCORES - 1).score) {
            return false;
        }

        entries.add(new Entry(name.strip(), score));
        sortScores(entries);

        if (entries.size() > MAX_SCORES) {
            entries.remove(MAX_SCORES);
        }

        saveScores(entries);
        return true;
    }

    /**
     * Hämtar topplistan i fallande poängordning och numrerar raderna från 1.
     * Exempelvis visas den första raden som {@code 1. Benjamin - 1500}.
     * Varje resultat får ett eget platsnummer även när flera har samma poäng.
     *
     * <p>Metoden skapar en ny array vid varje anrop. Ändringar i arrayen
     * påverkar inte resultatfilen.</p>
     *
     * @return en array med en sträng per resultat, eller en tom array om filen
     *         saknas eller saknar resultat
     * @throws IOException om filen inte kan läsas eller innehåller ogiltiga resultat
     */
    public String[] getHighScores() throws IOException {
        ArrayList<Entry> entries = readScores();
        String[] result = new String[entries.size()];

        for (int i = 0; i < entries.size(); i++) {
            Entry entry = entries.get(i);
            result[i] = (i + 1) + ". " + entry.name + " - " + entry.score;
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
        return name != null && !name.isBlank() && !name.contains(";")
                && !name.contains("\n") && !name.contains("\r");
    }

    /**
     * Läser varje ifylld rad i formatet {@code namn;poäng} och skapar ett
     * {@link Entry}-objekt för varje resultat. Tomma rader hoppas över.
     * Listan sorteras även om någon har ändrat ordningen i filen manuellt.
     *
     * @return en ny lista i fallande poängordning, tom om filen saknas eller är tom
     * @throws IOException om läsningen misslyckas, om fler än 20 resultat finns
     *         eller om en rad har fel antal fält, ogiltigt namn eller ogiltig heltalspoäng
     */
    private ArrayList<Entry> readScores() throws IOException {
        ArrayList<Entry> entries = new ArrayList<>();
        if (Files.notExists(FILE)) {
            return entries;
        }

        int lineNumber = 0;
        for (String line : Files.readAllLines(FILE)) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split(";", -1);
            if (parts.length != 2 || !validName(parts[0]) || entries.size() >= MAX_SCORES) {
                throw new IOException("Kontrollera rad " + lineNumber + " i " + FILE);
            }

            try {
                int score = Integer.parseInt(parts[1].strip());
                entries.add(new Entry(parts[0].strip(), score));
            } catch (NumberFormatException e) {
                throw new IOException("Ogiltig poäng på rad " + lineNumber + " i " + FILE, e);
            }
        }
        sortScores(entries);
        return entries;
    }

    /**
     * Sorterar resultaten på plats med urvalssortering (Selection Sort).
     * För varje position söker metoden efter det första högsta resultatet
     * i den återstående delen av listan. Mellanliggande resultat flyttas
     * ett steg åt höger för att behålla ordningen mellan spelare med lika poäng.
     *
     * @param entries listan som ska sorteras från högst till lägst poäng
     */
    private void sortScores(ArrayList<Entry> entries) {
        for (int i = 0; i < entries.size() - 1; i++) {
            int max = i;
            for (int j = i + 1; j < entries.size(); j++) {
                if (entries.get(j).score > entries.get(max).score) {
                    max = j;
                }
            }
            // Flytta in det högsta resultatet och skjut övriga ett steg åt höger.
            Entry best = entries.get(max);
            for (int j = max; j > i; j--) {
                entries.set(j, entries.get(j - 1));
            }
            entries.set(i, best);
        }
    }

    /**
     * Skriver resultaten i listans ordning till en tillfällig UTF-8-fil
     * i samma mapp som resultatfilen. När skrivningen är klar ersätts
     * resultatfilen i ett enda atomärt steg. Om filsystemet saknar stöd för
     * en sådan flytt avbryts sparningen.
     *
     * @param entries den sorterade listan med högst 20 resultat
     * @throws IOException om den tillfälliga filen inte kan skapas, skrivas,
     *         flyttas eller tas bort
     */
    private void saveScores(ArrayList<Entry> entries) throws IOException {
        // Skriv klart den nya listan innan den gamla filen ersätts.
        Path temp = Files.createTempFile(FILE.getParent(), "scores", ".tmp");
        try {
            try (BufferedWriter writer = Files.newBufferedWriter(temp)) {
                for (Entry entry : entries) {
                    writer.write(entry.name + ";" + entry.score);
                    writer.newLine();
                }
            }
            Files.move(temp, FILE, StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
