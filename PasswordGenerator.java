
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+";

    private static final String ALL_CHARACTERS =
            LOWERCASE + UPPERCASE + NUMBERS + SYMBOLS;

    public String generatePassword(int length) {

        if (length < 8 || length > 64) {
            throw new IllegalArgumentException(
                    "Password length must be between 8 and 64."
            );
        }

        List<Character> characters = new ArrayList<>();

        characters.add(randomCharacter(LOWERCASE));
        characters.add(randomCharacter(UPPERCASE));
        characters.add(randomCharacter(NUMBERS));
        characters.add(randomCharacter(SYMBOLS));

        while (characters.size() < length) {
            characters.add(randomCharacter(ALL_CHARACTERS));
        }

        Collections.shuffle(characters, RANDOM);

        StringBuilder password = new StringBuilder();

        for (char character : characters) {
            password.append(character);
        }

        return password.toString();
    }

    private char randomCharacter(String characters) {
        int index = RANDOM.nextInt(characters.length());
        return characters.charAt(index);
    }
}
