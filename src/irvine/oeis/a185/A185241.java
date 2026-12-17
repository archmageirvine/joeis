package irvine.oeis.a185;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.PokerHandCounts;

/**
 * A185241 Number of ways of getting a royal flush, other straight flush, four of a kind, full house, other flush, other straight, three of a kind, two pair, a pair, no pair in 6-card poker.
 * @author Georg Fischer
 */
public class A185241 extends FiniteSequence {

  /** Construct the sequence. */
  public A185241() {
    super(1, FINITE, PokerHandCounts.counts(6, true));
  }
}
