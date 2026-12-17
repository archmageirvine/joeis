package irvine.oeis.a002;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.PokerHandCounts;

/**
 * A002834 Number of ways of getting a straight flush, 4 of a kind, full house, flush, straight, 3 of a kind, 2 pair, a pair, nothing in a 3-card poker hand.
 * @author Sean A. Irvine
 */
public class A002834 extends FiniteSequence {

  /** Construct the sequence. */
  public A002834() {
    super(1, FINITE, PokerHandCounts.counts(3, false));
  }
}
