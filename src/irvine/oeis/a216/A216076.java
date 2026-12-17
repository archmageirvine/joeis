package irvine.oeis.a216;

import irvine.oeis.games.PokerHands;

/**
 * A216076 Number of ways in which each hand can be obtained in a game of 5-card poker, starting with the most probable category.
 * @author Georg Fischer
 */
public class A216076 extends PokerHands {

  /** Construct the sequence. */
  public A216076() {
    super(1, Deck.STANDARD, false, true, true);
  }
}
