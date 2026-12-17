package irvine.oeis.a053;

import irvine.oeis.games.PokerHands;

/**
 * A053086 Number of ways of getting no pair, a pair, 2 pair, 3 of a kind, other straight, other flush, full house, 4 of a kind, other straight flush, royal flush or 5 of a kind in 5-card poker with deuces wild.
 * @author Georg Fischer
 */
public class A053086 extends PokerHands {

  /** Construct the sequence. */
  public A053086() {
    super(1, Deck.DEUCES, true, true, true);
  }
}
