package irvine.oeis.a053;

import irvine.oeis.games.PokerHands;

/**
 * A053084 Number of ways of getting no pair, a pair, 2 pair, 3 of a kind, other straight, other flush, full house, 4 of a kind, other straight flush, royal flush or 5 of a kind in 5-card poker with two jokers wild.
 * @author Georg Fischer
 */
public class A053084 extends PokerHands {

  /** Construct the sequence. */
  public A053084() {
    super(1, Deck.JOKERS, true, true, true);
  }
}
