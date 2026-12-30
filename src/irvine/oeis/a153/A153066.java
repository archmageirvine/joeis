package irvine.oeis.a153;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A153066 Continued fraction for L(2, chi3), where L(s, chi3) is the Dirichlet L-function for the non-principal character modulo 3.
 * @author Gregory Morse
 */
public class A153066 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A153066() {
    // Alternating the signs of the Dirichlet series multiplies L by 3/2.
    // Euler-transform the resulting alternating pairs (3k+1)^-2 + (3k+2)^-2.
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int n = Math.max(8, 8 - precision);
        final int bits = n + Z.valueOf(n).bitLength();
        final Z one = Z.ONE.shiftLeft(bits);
        final Z[] d = new Z[n];
        for (int k = 0; k < n; ++k) {
          final long a = 3L * k + 1;
          d[k] = one.divide(a * a).add(one.divide((a + 1) * (a + 1)));
        }
        Z sum = Z.ZERO;
        for (int j = 1; j <= n; ++j) {
          sum = sum.add(d[0].shiftRight(j));
          for (int k = 0; k < n - j; ++k) {
            d[k] = d[k].subtract(d[k + 1]);
          }
        }
        return scale(sum.multiply2().divide(3), -bits - precision);
      }
    });
  }
}
