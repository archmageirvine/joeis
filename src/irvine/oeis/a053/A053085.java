package irvine.oeis.a053;

import irvine.oeis.games.PokerHands;

/**
 * A053085 Number of ways of getting 5 of a kind, royal flush, other straight flush, 4 of a kind, full house, other flush, other straight, 3 of a kind, 2 pair, a pair or no pair in 5-card poker with deuces wild.
 * @author Georg Fischer
 */
public class A053085 extends PokerHands {

  /** Construct the sequence. */
  public A053085() {
    super(1, Deck.DEUCES, true, false, true);
  }
}
