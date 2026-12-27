package irvine.oeis.a070;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A070308 "Canada perfect numbers": n such that the sum of digits^2 of n equals the sum of d|n, 1&lt;d&lt;n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A070308 extends FiniteSequence {

  /** Construct the sequence. */
  public A070308() {
    super(1, FINITE, new Z[0]);
    // A composite d-digit solution satisfies sqrt(n) <= 81*d, so d <= 6.
    final int[] sums = new int[486 * 486 + 1];
    for (int d = 2; 2 * d < sums.length; ++d) {
      for (int k = 2 * d; k < sums.length; k += d) {
        sums[k] += d;
      }
    }
    for (int k = 2; k < sums.length; ++k) {
      if (sums[k] == Functions.DIGIT_SUM_SQUARES.i(k)) {
        add(Z.valueOf(k));
      }
    }
  }
}
