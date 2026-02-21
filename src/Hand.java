final public class Hand extends Cards {
    public void hit(Card newCard) {
        if (isBusted()) return;
        push(newCard);
    }

    public boolean isBusted() {
        return getTotal() > 21;
    }
}
