package irvine.oeis.a014;

import irvine.math.z.Binomial;
import irvine.oeis.FiniteSequence;
import irvine.oeis.games.PokerHandCounts;

/**
 * A014353 Chance of getting nothing, a pair, 2 pair, 3 of a kind, other straight, other flush, full house, 4 of a kind, other straight flush, or a royal flush in poker is 1 in a(n) (rounded to nearest integer).
 * @author Sean A. Irvine
 */
public class A014353 extends FiniteSequence {

  private static long[] odds() {
    final long[] counts = PokerHandCounts.counts(5, true);
    final long total = Binomial.binomial(52, 5).longValueExact();
    final long[] odds = new long[counts.length];
    for (int k = 0; k < odds.length; ++k) {
      odds[odds.length - 1 - k] = (total + counts[k] / 2) / counts[k];
    }
    return odds;
  }

  /** Construct the sequence. */
  public A014353() {
    super(1, FINITE, odds());
  }
}
