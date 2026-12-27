package irvine.oeis.a005;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a003.A003438;

/**
 * A005466 5 X 5 stochastic matrices of integers.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A005466 extends FiniteSequence {

  // Expand the Ehrhart polynomial in binomial(n + r + j - 1, r + 2j - 1).
  // At n = j the coefficient is 1, so we can solve in increasing order.
  static Z[] coefficients(final int r, final Sequence counts) {
    final Z[] a = new Z[(r - 1) * (r - 2) / 2 + 1];
    for (int n = 0; n < a.length; ++n) {
      a[n] = counts.next();
      for (int j = 0; j < n; ++j) {
        a[n] = a[n].subtract(Binomial.binomial(n + r + j - 1, n - j).multiply(a[j]));
      }
    }
    return a;
  }

  /** Construct the sequence. */
  public A005466() {
    super(0, FINITE, coefficients(5, new A003438()));
  }
}
