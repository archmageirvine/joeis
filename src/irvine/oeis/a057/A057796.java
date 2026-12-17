package irvine.oeis.a057;

import irvine.oeis.games.PokerHands;

/**
 * A057796 Number of ways of getting 5 of a kind, a straight flush, 4 of a kind, full house, flush, straight, 3 of a kind, 2 pair, a pair in deuces-wild poker.
 * @author Georg Fischer
 */
public class A057796 extends PokerHands {

  /** Construct the sequence. */
  public A057796() {
    super(0, Deck.DEUCES, false, false, false);
  }
}
