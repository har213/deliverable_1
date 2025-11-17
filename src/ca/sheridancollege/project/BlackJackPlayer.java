// BlackjackPlayer.java
package ca.sheridancollege.project;

import java.util.ArrayList;

/**
 * Blackjack player with a hand of cards.
 *
 * @author Harnoor
 */
public class BlackJackPlayer extends Player {

	private ArrayList<Card> hand = new ArrayList<>();

	public BlackJackPlayer(String name) {
		super(name);
	}

	public void addCard(Card card) {
		hand.add(card);
	}

	public ArrayList<Card> getHand() {
		return hand;
	}

	/**
	 * Calculate the Blackjack value of the hand. Aces can be 11 or 1.
	 */
	public int getHandValue() {
		int sum = 0;
		int aces = 0;

		for (Card c : hand) {
			if (c instanceof PlayingCard) {
				PlayingCard pc = (PlayingCard) c;
				int value = pc.getRank().getValue();
				sum += value;
				if (pc.getRank() == PlayingCard.Rank.ACE) {
					aces++;
				}
			}
		}

		// Adjust Aces from 11 to 1 if we are bust
		while (sum > 21 && aces > 0) {
			sum -= 10; // treat one Ace as 1 instead of 11
			aces--;
		}

		return sum;
	}

	@Override
	public void play() {
		// Game controls the flow; no logic here for now.
	}
}
