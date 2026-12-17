package irvine.oeis.a057;

import irvine.oeis.games.PokerHands;

/**
 * A057797 Number of ways of getting 5 of a kind, a straight flush, full house, flush, 4 of a kind, straight, 2 pair, 3 of a kind, a pair in deuces-wild poker.
 * @author Georg Fischer
 */
public class A057797 extends PokerHands {

  /** Construct the sequence. */
  public A057797() {
    super(0, Deck.DEUCES, Ranking.FULL_HOUSE_FIRST);
  }
}
