import java.util.Random;

public class PasswordGenerator {
    public String generatePassword(char[] characters, int length) {
        String password = "";
        Random random = new Random();
        int currentLength=0;
        while (currentLength<length) {
            password+=characters[random.nextInt(0, characters.length)];
            currentLength++;
        }

        return password;
    }

    public boolean hasUppercaseLetters(String password) {
        int uppercaseCharacters = 0;
        char[] uppercaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        for (int i=0; i<uppercaseLetters.length; i++) {
            if (password.contains(Character.toString(uppercaseLetters[i]))) {
                uppercaseCharacters++;
            }
        }
        return uppercaseCharacters>=2;
    }

    public String getSafePassword() {
        char[] characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890!§$%&/()=?".toCharArray();
        String password = generatePassword(characters, 100);
        while (!hasDigits(password) && !hasSpecialSigns(password) && !hasLowercaseLetters(password) && !hasUppercaseLetters(password)) {
            password = generatePassword(characters, 100);
        }
        return password;
    }

    public boolean hasLowercaseLetters(String password) {
        int lowercaseCharacters = 0;
        char[] lowercaseLetters = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        for (int i=0; i<lowercaseLetters.length; i++) {
            if (password.contains(Character.toString(lowercaseLetters[i]))) {
                lowercaseCharacters++;
            }
        }
        return lowercaseCharacters>=2;
    }

    public boolean hasDigits(String password) {
        int digitCharacters = 0;
        char[] digitLetters = "1234567890".toCharArray();
        for (int i=0; i<digitLetters.length; i++) {
            if (password.contains(Character.toString(digitLetters[i]))) {
                digitCharacters++;
            }
        }
        return digitCharacters>=2;
    }

    public boolean hasSpecialSigns(String password) {
        int signCharacters = 0;
        char[] signLetters = "!$%&/()=?".toCharArray();
        for (int i=0; i<signLetters.length; i++) {
            if (password.contains(Character.toString(signLetters[i]))) {
                signCharacters++;
            }
        }
        return signCharacters>=2;
    }
}
