import java.util.Scanner;

final public class Game {
    private final Deck deck;
    private final Hand dealer;
    private final Hand player;
    private final Scanner scanner;

    private boolean dealerShows;
    private boolean isGameOver;

    Game() {
        this.deck = new Deck();
        this.dealer = new Hand();
        this.player = new Hand();
        this.isGameOver = false;
        this.scanner = new Scanner(System.in);
    }

    private static void clearConsole() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    private void playersTurn() {
        while (true) {
            updateScreen("Player: Your turn!");
            System.out.println("Hit?");
            boolean hit = this.scanner.nextBoolean();
            System.out.println();

            if (hit) {
                Card nextCard = this.deck.flip();
                this.player.hit(nextCard);
            } else {
                break;
            }

            if (this.player.isBusted()) {
                updateScreen("Player: You're busted!");
                this.isGameOver = true;
                break;
            }
        }
    }

    private void dealersTurn() {
        while (!this.dealer.isBusted() && this.dealer.getTotal() < 17) {
            Card nextCard = this.deck.flip();
            this.dealer.hit(nextCard);
        }
        if (this.dealer.isBusted()){
            updateScreen("Dealer: You're busted!");
            this.isGameOver = true;
        }
    }

    private void deal() {
        for (int i = 0; i < 2; i++) {
            Card dealerCard = deck.flip();
            Card playerCard = deck.flip();
            dealer.hit(dealerCard);
            player.hit(playerCard);
        }
    }

    private void updateScreen(String message) {
        Game.clearConsole();

        System.out.println("~~Black Jack~~");
        System.out.println(message);

        if (this.dealerShows) {
            System.out.printf("Dealer (%d): %s\n", this.dealer.getTotal(), dealer);
        } else {
            System.out.printf("Dealer (%d): %s\n", this.dealer.getTotal(1), dealer.getCards().getFirst() + ", ??");
        }
        System.out.printf("Player (%d): %s\n", this.player.getTotal(), player);
    }

    public void reset() {
        this.deck.reset();
        this.dealer.reset();
        this.player.reset();
        this.dealerShows = false;
        this.isGameOver = false;
    }

    public void start() {
        deal();
        playersTurn();

        if (this.isGameOver) {
            updateScreen("Player: Loses!");
            return;
        }
        this.dealerShows = true;

        dealersTurn();
        if (this.isGameOver) {
            updateScreen("Player: Wins!");
            return;
        }

        if (this.dealer.getTotal() > this.player.getTotal()) {
            updateScreen("Player: Loses!");
        } else if (this.dealer.getTotal() == this.player.getTotal()) {
            updateScreen("Game: Tied!");
        } else {
            updateScreen("Player: Wins!");
        }
        this.isGameOver = true;
    }
}
