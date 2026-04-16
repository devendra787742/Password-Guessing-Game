import java.util.*;

public class PasswordGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] passwords = {"java", "code", "game", "play", "test"};
        Random rand = new Random();

        String password = passwords[rand.nextInt(passwords.length)];
        int attempts = 5;

        System.out.println("🎮 Password Guessing Game");
        System.out.println("Hint: Password has " + password.length() + " letters");

        while (attempts > 0) {
            System.out.print("Enter your guess: ");
            String guess = sc.nextLine();

            if (guess.equals(password)) {
                System.out.println("🎉 Correct! You guessed the password.");
                return;
            }

            // Hint system
            System.out.print("Hint: ");
            for (int i = 0; i < Math.min(guess.length(), password.length()); i++) {
                if (guess.charAt(i) == password.charAt(i)) {
                    System.out.print(guess.charAt(i));
                } else {
                    System.out.print("_");
                }
            }

            System.out.println();
            attempts--;
            System.out.println("Attempts left: " + attempts);
        }

        System.out.println("😢 You lost! Password was: " + password);
    }
}