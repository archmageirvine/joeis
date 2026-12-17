package irvine.oeis.a057;

import irvine.oeis.games.PokerHands;

/**
 * A057807 Number of ways of getting (at least) 5 of a kind, a straight flush, 4 of a kind, flush, full house, straight, 3 of a kind, 2 pair, a pair in wild-card poker with 1 joker.
 * @author Georg Fischer
 */
public class A057807 extends PokerHands {

  /** Construct the sequence. */
  public A057807() {
    super(0, Deck.JOKER, Ranking.FLUSH_BEFORE_FULL_HOUSE);
  }
}
