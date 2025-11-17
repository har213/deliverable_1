// Deck.java
package ca.sheridancollege.project;

/**
 * A standard 52-card deck for Blackjack.
 *
 * @author Harnoor
 */
public class Deck extends GroupOfCards {

	public Deck() {
		super(52);

		// Fill the deck
		for (PlayingCard.Suit suit : PlayingCard.Suit.values()) {
			for (PlayingCard.Rank rank : PlayingCard.Rank.values()) {
				getCards().add(new PlayingCard(suit, rank));
			}
		}

		shuffle();
	}

	/**
	 * Deal one card from the top of the deck.
	 *
	 * @return Card or null if empty
	 */
	public Card deal() {
		if (getCards().isEmpty()) {
			return null;
		}
		return getCards().remove(0);
	}
}
