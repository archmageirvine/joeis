package irvine.oeis.a053;

import irvine.oeis.games.PokerHands;

/**
 * A053081 Number of ways of getting no pair, a pair, 2 pair, 3 of a kind, other straight, other flush, full house, 4 of a kind, straight flush or 5 of a kind in 5-card poker when joker is wild.
 * @author Georg Fischer
 */
public class A053081 extends PokerHands {

  /** Construct the sequence. */
  public A053081() {
    super(1, Deck.JOKER, false, true, true);
  }
}
