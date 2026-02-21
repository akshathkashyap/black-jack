public enum Suit {
    HEARTS("♥"),
    DIAMONDS("♦"),
    CLUBS("♣"),
    SPADES("♠");

    private final String SYMBOL;

    Suit(String symbol) {
        this.SYMBOL = symbol;
    }

    @Override
    public String toString() {
        return SYMBOL;
    }
}
