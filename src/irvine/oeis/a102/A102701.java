package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A102701 Non-"Ding!Bong!" numbers: positive numbers which are not a positive linear combination of 5's and 7's.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A102701 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset first number to test
   * @param a first summand
   * @param b second summand, coprime to the first
   */
  protected A102701(final int offset, final int a, final int b) {
    super(offset, FINITE, new Z[0]);
    // Nonempty sums only. The largest missing number is ab - a - b.
    final boolean[] sum = new boolean[(a - 1) * (b - 1)];
    for (int n = offset; n < sum.length; ++n) {
      sum[n] = n == a || n == b || (n > a && sum[n - a]) || (n > b && sum[n - b]);
      if (!sum[n]) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A102701() {
    this(1, 5, 7);
  }
}
