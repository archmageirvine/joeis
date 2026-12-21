package irvine.oeis.a344;

import irvine.oeis.PrimeFactorWords;

/**
 * A344652 Number of permutations of the prime indices of n with no adjacent triples (..., x, y, z, ...) such that x &lt;= y &lt;= z.
 * @author Gregory Morse
 */
public class A344652 extends PrimeFactorWords {

  private static boolean valid(final int[] w) {
    for (int k = 2; k < w.length; ++k) {
      if (w[k - 2] <= w[k - 1] && w[k - 1] <= w[k]) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A344652() {
    super(1, w -> valid(w));
  }
}
