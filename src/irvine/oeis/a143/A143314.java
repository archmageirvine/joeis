package irvine.oeis.a143;

import irvine.math.z.Binomial;
import irvine.oeis.FiniteSequence;
import irvine.oeis.games.PokerHandCounts;

/**
 * A143314 Number of hands of n cards containing a straight flush (for n=1 to 52).
 * @author Georg Fischer
 */
public class A143314 extends FiniteSequence {

  private static long[] counts() {
    // Enumerate one suit, then convolve the four independent complements.
    final long[] suit = new long[14];
    for (int mask = 0; mask < 1 << 13; ++mask) {
      if (!PokerHandCounts.straight(mask, 5)) {
        ++suit[Integer.bitCount(mask)];
      }
    }
    long[] avoid = {1};
    for (int s = 0; s < 4; ++s) {
      final long[] next = new long[avoid.length + 13];
      for (int k = 0; k < avoid.length; ++k) {
        for (int j = 0; j < suit.length; ++j) {
          next[k + j] += avoid[k] * suit[j];
        }
      }
      avoid = next;
    }
    final long[] counts = new long[52];
    for (int n = 1; n <= counts.length; ++n) {
      counts[n - 1] = Binomial.binomial(52, n).longValueExact() - avoid[n];
    }
    return counts;
  }

  /** Construct the sequence. */
  public A143314() {
    super(1, FINITE, counts());
  }
}
