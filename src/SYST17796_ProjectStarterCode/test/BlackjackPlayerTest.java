package SYST17796_ProjectStarterCode.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import ca.sheridancollege.project.BlackJackPlayer;
import ca.sheridancollege.project.PlayingCard;

public class BlackjackPlayerTest {
	@Test
	public void emptyHandShouldHaveValueZero() {
		BlackJackPlayer player = new BlackJackPlayer("Test");
		assertEquals(0, player.getHandValue());
	}

	@Test
	public void handWithoutAcesShouldSumStraight() {
		BlackJackPlayer player = new BlackJackPlayer("Test");

		player.addCard(new PlayingCard(PlayingCard.Suit.HEARTS, PlayingCard.Rank.FIVE)); // 5
		player.addCard(new PlayingCard(PlayingCard.Suit.CLUBS, PlayingCard.Rank.SEVEN)); // 7

		assertEquals(12, player.getHandValue());
	}

	@Test
	public void singleAceShouldCountAsElevenIfNoBust() {
		BlackJackPlayer player = new BlackJackPlayer("Test");

		player.addCard(new PlayingCard(PlayingCard.Suit.HEARTS, PlayingCard.Rank.ACE)); // 11
		player.addCard(new PlayingCard(PlayingCard.Suit.CLUBS, PlayingCard.Rank.SIX)); // 6

		assertEquals(17, player.getHandValue());
	}

	@Test
	public void aceShouldDowngradeToOneToAvoidBust() {
		BlackJackPlayer player = new BlackJackPlayer("Test");

		// Ace (11) + Nine (9) + King (10) = 30 -> Ace becomes 1 => 20
		player.addCard(new PlayingCard(PlayingCard.Suit.HEARTS, PlayingCard.Rank.ACE));
		player.addCard(new PlayingCard(PlayingCard.Suit.CLUBS, PlayingCard.Rank.NINE));
		player.addCard(new PlayingCard(PlayingCard.Suit.SPADES, PlayingCard.Rank.KING));

		assertEquals(20, player.getHandValue());
	}
}