package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Simple Blackjack game using the base framework.
 *
 * @author Harnoor
 */
public class BlackJackGame extends Game {

	private Deck deck;
	private BlackJackPlayer dealer;
	private BlackJackPlayer player;

	public BlackJackGame() {
		super("Blackjack");

		deck = new Deck();
		dealer = new BlackJackPlayer("Dealer");
		player = new BlackJackPlayer("Player");

		ArrayList<Player> players = new ArrayList<>();
		players.add(player);
		players.add(dealer);
		setPlayers(players);
	}

	@Override
	public void play() {
		Scanner input = new Scanner(System.in);

		// initial deal – 2 cards each
		player.addCard(deck.deal());
		player.addCard(deck.deal());
		dealer.addCard(deck.deal());
		dealer.addCard(deck.deal());

		// Player turn
		String choice;
		do {
			System.out.println("\nYour hand: " + player.getHand() + " = " + player.getHandValue());
			System.out.println("Dealer shows: " + dealer.getHand().get(0));

			if (player.getHandValue() >= 21) {
				break;
			}

			System.out.print("Hit or stand? ");
			choice = input.nextLine().trim();

			if (choice.equalsIgnoreCase("hit")) {
				player.addCard(deck.deal());
			}

		} while (choice.equalsIgnoreCase("hit"));

		// Dealer turn – hits until 17 or more
		while (dealer.getHandValue() < 17) {
			dealer.addCard(deck.deal());
		}

		declareWinner();
	}

	@Override
	public void declareWinner() {
		int playerValue = player.getHandValue();
		int dealerValue = dealer.getHandValue();

		System.out.println("\nFinal Results:");
		System.out.println("Player: " + player.getHand() + " = " + playerValue);
		System.out.println("Dealer: " + dealer.getHand() + " = " + dealerValue);

		if (playerValue > 21) {
			System.out.println("Dealer wins! Player busts.");
		} else if (dealerValue > 21) {
			System.out.println("Player wins! Dealer busts.");
		} else if (playerValue > dealerValue) {
			System.out.println("Player wins!");
		} else if (dealerValue > playerValue) {
			System.out.println("Dealer wins!");
		} else {
			System.out.println("It's a tie!");
		}
	}
}
