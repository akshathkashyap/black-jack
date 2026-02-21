import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        Scanner scanner = new Scanner(System.in);

        while(true) {
            game.start();

            System.out.println("Play again?");
            boolean playAgain = scanner.nextBoolean();
            if (!playAgain) {
                break;
            } else {
                game.reset();
            }
        }
        scanner.close();
    }
}
