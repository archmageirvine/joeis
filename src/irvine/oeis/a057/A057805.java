package irvine.oeis.a057;

import irvine.oeis.games.PokerHands;

/**
 * A057805 Number of ways of getting (at least) 5 of a kind, a straight flush, flush, 4 of a kind, full house, straight, 3 of a kind, 2 pair, a pair in wild-card poker with deuces wild.
 * @author Georg Fischer
 */
public class A057805 extends PokerHands {

  /** Construct the sequence. */
  public A057805() {
    super(0, Deck.DEUCES, Ranking.FLUSH_FIRST);
  }
}
