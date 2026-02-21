final public class Card {
    private final Face FACE;
    private final Suit SUIT;

    Card(Face face, Suit suit) {
        this.FACE = face;
        this.SUIT = suit;
    }

    public int[] getValue() {
        return this.FACE.getValue();
    }

    @Override
    public String toString() {
        return this.FACE.toString() + this.SUIT.toString();
    }
}
