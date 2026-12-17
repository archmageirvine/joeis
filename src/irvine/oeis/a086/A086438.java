package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A086438 Probability of obtaining a run of n consecutive cards of the same color in a deck of 52, normalized by binomial(52,26).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A086438 extends FiniteSequence {

  protected static final Z TOTAL = Binomial.binomial(52, 26);

  // Words ending in a run of the first color of length less than n.
  private static Z avoid(final int n) {
    final long[][] ways = new long[27][27];
    ways[0][0] = 1;
    for (int total = 1; total <= 52; ++total) {
      for (int i = Math.max(1, total - 26); i <= Math.min(26, total); ++i) {
        final int j = total - i;
        for (int k = 1; k < n && k <= i; ++k) {
          ways[i][j] += ways[j][i - k];
        }
      }
    }
    return Z.valueOf(ways[26][26]).multiply2();
  }

  /** Construct the sequence. */
  public A086438() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 52; ++n) {
      add(TOTAL.subtract(avoid(n)));
    }
  }
}
