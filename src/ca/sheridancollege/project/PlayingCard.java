// PlayingCard.java
package ca.sheridancollege.project;

/**
 * Playing card with suit and rank for Blackjack.
 *
 * @author Harnoor
 */
public class PlayingCard extends Card {

	public enum Suit {
		HEARTS, DIAMONDS, CLUBS, SPADES
	}

	public enum Rank {
		TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6), SEVEN(7), EIGHT(8), NINE(9), TEN(10), JACK(10), QUEEN(10), KING(10),
		ACE(11);

		private final int value;

		Rank(int value) {
			this.value = value;
		}

		public int getValue() {
			return value;
		}
	}

	private Suit suit;
	private Rank rank;

	public PlayingCard(Suit suit, Rank rank) {
		this.suit = suit;
		this.rank = rank;
	}

	public Suit getSuit() {
		return suit;
	}

	public Rank getRank() {
		return rank;
	}

	@Override
	public String toString() {
		return rank + " of " + suit;
	}
}
