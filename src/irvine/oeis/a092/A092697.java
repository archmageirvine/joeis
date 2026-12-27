package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A092697 For 1 &lt;= n &lt;= 9, a(n) = least number m such that the product n*m is obtained merely by shifting the rightmost digit of m to the left end (a finite sequence).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A092697 extends FiniteSequence {

  private static Z least(final int n) {
    // For d digits with final digit k, (10n - 1)m = k(10^d - 1).
    for (Z power = Z.TEN; ; power = power.multiply(10)) {
      for (int k = n; k <= 9; ++k) {
        final Z[] qr = power.subtract(1).multiply(k).divideAndRemainder(Z.valueOf(10L * n - 1));
        if (qr[1].isZero()) {
          return qr[0];
        }
      }
    }
  }

  /** Construct the sequence. */
  public A092697() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 9; ++n) {
      add(least(n));
    }
  }
}
