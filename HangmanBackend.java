
package Hangmangame;

import java.util.*;

public class HangmanBackend {

    // Category -> Difficulty -> Words
    private HashMap<String, HashMap<String, TreeSet<String>>> categories
            = new HashMap<>();

    // Guessed letters
    private HashSet<Character> guessedLetters = new HashSet<>();

    // Letter frequency tracking
    private HashMap<Character, Integer> letterTracking = new HashMap<>();

    private String word;
    private String selectedCategory;
    private String selectedDifficulty;

    private int wrongGuesses = 0;
    private final int maxAttempts = 6;

    private Random random = new Random();

    // Constructor
    public HangmanBackend() {

        // FRUITS
        addCategory("Fruits",
                new String[]{"FIG", "KIWI", "PEAR"},
                new String[]{"BANANA", "ORANGE", "PAPAYA"},
                new String[]{"PINEAPPLE", "WATERMELON", "STRAWBERRY"}
        );

        // VEGETABLES
        addCategory("Vegetables",
                new String[]{"PEA", "YAM", "OKRA"},
                new String[]{"CARROT", "POTATO", "ONIONS"},
                new String[]{"CAULIFLOWER", "CUCUMBER", "EGGPLANT"}
        );

        // TECHNOLOGIES
        addCategory("Technologies",
                new String[]{"JAVA", "WIFI", "CODE"},
                new String[]{"PYTHON", "LAPTOP", "TABLET"},
                new String[]{"COMPUTER", "KEYBOARD", "SOFTWARE"}
        );

        // PAKISTANI DRAMAS
        addCategory("Pakistani Dramas",
                new String[]{"DIL", "NOOR", "RAAT"},
                new String[]{"HUMSAFAR", "PARIZAAD", "KHUDDAUR"},
                new String[]{"SUNOCHANDA", "ISHQMURSHID",
                              "ZINDAGIGULZARHAI"}
        );
    }

    // Category ke andar difficulty aur words add karna
    private void addCategory(String category,
                             String[] easyWords,
                             String[] mediumWords,
                             String[] hardWords) {

        HashMap<String, TreeSet<String>> levels = new HashMap<>();

        levels.put("Easy", new TreeSet<>(Arrays.asList(easyWords)));
        levels.put("Medium", new TreeSet<>(Arrays.asList(mediumWords)));
        levels.put("Hard", new TreeSet<>(Arrays.asList(hardWords)));

        categories.put(category, levels);
    }

    // Naya game start karna
    public void startNewGame(String category, String difficulty) {

        guessedLetters.clear();
        letterTracking.clear();
        wrongGuesses = 0;

        // Selected category aur difficulty save karo
        selectedCategory = category;
        selectedDifficulty = difficulty;

        // Category check karo
        if (!categories.containsKey(category)) {
            throw new IllegalArgumentException("Invalid category!");
        }

        // Difficulty check karo
        HashMap<String, TreeSet<String>> levels =
                categories.get(category);

        if (!levels.containsKey(difficulty)) {
            throw new IllegalArgumentException("Invalid difficulty!");
        }

        // Selected level ke words lo
        TreeSet<String> selectedWords = levels.get(difficulty);

        // Random word select karo
        ArrayList<String> availableWords =
                new ArrayList<>(selectedWords);

        int index = random.nextInt(availableWords.size());

        word = availableWords.get(index);
    }

    // Letter guess karna
    public boolean checkGuess(char letter) {

        letter = Character.toUpperCase(letter);

        if (word == null || isGameOver()
                || isWon() || guessedLetters.contains(letter)) {
            return false;
        }

        guessedLetters.add(letter);

        if (word.contains(String.valueOf(letter))) {

            int count = 0;

            for (char c : word.toCharArray()) {
                if (c == letter) {
                    count++;
                }
            }

            letterTracking.put(letter, count);

            return true;

        } else {

            wrongGuesses++;
            return false;
        }
    }

    // Hidden word display karna
    public String getDisplayedWord() {

        if (word == null) {
            return "";
        }

        StringBuilder display = new StringBuilder();

        for (char letter : word.toCharArray()) {

            if (guessedLetters.contains(letter)) {
                display.append(letter).append(" ");
            } else {
                display.append("_ ");
            }
        }

        return display.toString();
    }

    // Player jeet gaya?
    public boolean isWon() {

        if (word == null) {
            return false;
        }

        return !getDisplayedWord().contains("_");
    }

    // Game over?
    public boolean isGameOver() {
        return wrongGuesses >= maxAttempts;
    }

    // GETTERS

    public String getSelectedWord() {
        return word;
    }

    public String getSelectedCategory() {
        return selectedCategory;
    }

    public String getSelectedDifficulty() {
        return selectedDifficulty;
    }

    public int getWrongGuesses() {
        return wrongGuesses;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getRemainingAttempts() {
        return maxAttempts - wrongGuesses;
    }

    public HashSet<Character> getGuessedLetters() {
        return guessedLetters;
    }

    public HashMap<Character, Integer> getLetterTracking() {
        return letterTracking;
    }

    // Available categories
    public Set<String> getCategories() {
        return categories.keySet();
    }

    // Available difficulty levels
    public String[] getDifficulties() {
        return new String[]{"Easy", "Medium", "Hard"};
    }
}
