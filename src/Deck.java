import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final public class Deck extends Cards {
    final private static Card[] DECK = new Card[52];

    static {
        int deckIndex = 0;
        for (Suit suit : Suit.values()) {
            for (Face face : Face.values()) {
                Deck.DECK[deckIndex] = new Card(face, suit);
                deckIndex++;
            }
        }
    }

    Deck() {
        reset();
    }

    public Card[] shuffle() {
        List<Card> deckList = new ArrayList<>(Arrays.asList(Deck.DECK));
        Collections.shuffle(deckList);
        return deckList.toArray(new Card[52]);
    }

    public Card flip() {
        if (size() > 0) return pop();
        return null;
    }

    @Override
    public void reset() {
        super.reset();
        Card[] cards = shuffle();
        for (Card card : cards) push(card);
    }
}
