package SYST17796_ProjectStarterCode.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import ca.sheridancollege.project.Card;
import ca.sheridancollege.project.Deck;

public class DeckTest {
	@Test
	public void deckShouldStartWith52Cards() {
		Deck deck = new Deck();
		assertEquals(52, deck.getCards().size());
	}

	@Test
	public void dealingCardShouldReduceDeckSizeByOne() {
		Deck deck = new Deck();
		int initialSize = deck.getCards().size();

		Card dealt = deck.deal();

		assertNotNull(dealt);
		assertEquals(initialSize - 1, deck.getCards().size());
	}

	@Test
	public void deckShouldEventuallyRunOutOfCards() {
		Deck deck = new Deck();

		for (int i = 0; i < 52; i++) {
			assertNotNull("Card " + i + " should not be null", deck.deal());
		}

		// 53rd deal -> null
		assertNull(deck.deal());
	}
}
