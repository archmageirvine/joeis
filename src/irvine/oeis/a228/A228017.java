package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A228017 Numbers m divisible by the sum of any k-subset of digits of m with k &gt;= 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A228017 extends FiniteSequence {

  private static boolean accept(final int n, final int digits, final int sum) {
    if (digits == 0) {
      return true;
    }
    final int d = digits % 10;
    return d != 0 && n % (sum + d) == 0 && accept(n, digits / 10, sum + d) && accept(n, digits / 10, sum);
  }

  /** Construct the sequence. */
  public A228017() {
    super(1, FINITE, new Z[0]);
    // Five digits force a nonempty consecutive sum divisible by 5,
    // impossible since the digits must be nonzero and the number even.
    for (int n = 1; n < 10000; ++n) {
      if (accept(n, n, 0)) {
        add(Z.valueOf(n));
      }
    }
  }
}
