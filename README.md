# ♠ Blackjack (Java)

A terminal-based Blackjack game written in Java. Play against the dealer with standard rules, including smart Ace handling (1 or 11).

---

## Getting Started

### Requirements

- Java 17 or higher

### Compile

```bash
javac *.java
```

### Run

```bash
java Main
```

---

## How to Play

1. You and the dealer are each dealt two cards. The dealer's second card is hidden.
2. On your turn, you'll be asked **"Hit?"** — type `true` to take another card, or `false` to stand.
3. If your hand exceeds 21, you **bust** and lose automatically.
4. Once you stand, the dealer plays. The dealer must hit until their total is 17 or more.
5. If the dealer busts, you win. Otherwise, the higher hand wins (ties are a push).
6. After each round, you'll be asked **"Play again?"** — type `true` to play again or `false` to quit.

### Aces

Aces are worth **11** unless that would cause a bust, in which case they count as **1**.

---

## Project Structure

```
├── Main.java       # Entry point — game loop and play-again logic
├── Game.java       # Core game flow: dealing, player/dealer turns, win conditions
├── Deck.java       # A full 52-card deck with shuffling
├── Hand.java       # A player or dealer's hand, with bust detection
├── Cards.java      # Abstract base class for Deck and Hand (shared card list logic)
├── Card.java       # A single card with a face and suit
├── Face.java       # Enum for card faces (TWO through ACE) with point values
└── Suit.java       # Enum for suits (♥ ♦ ♣ ♠)
```

---

## Example Gameplay

```
~~Black Jack~~
Player: Your turn!
Dealer (7): 7♣, ??
Player (14): 9♦, 5♥
Hit?
false

~~Black Jack~~
Player: Wins!
Dealer (16): 7♣, 9♠
Player (14): 9♦, 5♥

Play again?
```

---

## Rules Reference

| Scenario | Outcome |
|---|---|
| Player busts (> 21) | Player loses |
| Dealer busts (> 21) | Player wins |
| Dealer total > Player total | Player loses |
| Dealer total == Player total | Tie (push) |
| Player total > Dealer total | Player wins |
| Dealer hand < 17 | Dealer must hit |
