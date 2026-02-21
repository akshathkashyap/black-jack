import java.util.ArrayList;
import java.util.Arrays;

public abstract class Cards {
    private final ArrayList<Card> CARDS = new ArrayList<>();

    protected void push(Card newCard) {
        this.CARDS.add(newCard);
    }

    protected Card pop() {
        return this.CARDS.removeLast();
    }

    public int size() {
        return this.CARDS.size();
    }

    public ArrayList<Card> getCards() {
        return this.CARDS;
    }

    public int getTotal() {
        return getTotal(size());
    }

    public int getTotal(int n) {
        ArrayList<Card> specialCards = new ArrayList<>();
        int total = 0;

        for (Card card : this.CARDS.subList(0, n)) {
            int[] values = card.getValue();

            if (values.length > 1) {
                specialCards.add(card);
                continue;
            }

            total += values[0];
        }

        for (Card specialCard : specialCards) {
            int[] values = specialCard.getValue();
            Arrays.sort(values);

            for (int i = values.length - 1; i >= 0; i--) {
                if (i == 0) {
                    total += values[i];
                    break;
                }
                if (total + values[i] > 21) continue;

                total += values[i];
                break;
            }
        }

        return total;
    }

    public void reset() {
        this.CARDS.clear();
    }

    @Override
    public String toString() {
        ArrayList<String> cards = new ArrayList<>();
        for (Card card : this.CARDS) cards.add(card.toString());
        return String.join(", ", cards);
    }
}
