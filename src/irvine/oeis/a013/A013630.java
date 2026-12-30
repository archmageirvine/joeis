package irvine.oeis.a013;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A013630 Irregular triangle read by rows, giving coefficients of polynomials arising as numerators of certain Hilbert series.
 * @author Gregory Morse
 */
public class A013630 extends Sequence2 {

  private int mN = 1;
  private int mK = 0;

  // Difference of the central and adjacent coefficients of (1+...+x^d)^(2n).
  private Z dimension(final int n, final int d) {
    Z sum = Z.ZERO;
    for (int j = 0; j * (d + 1) <= n * d; ++j) {
      sum = sum.signedAdd((j & 1) == 0, Binomial.binomial(2 * n, j).multiply(Binomial.binomial(n * d - j * (d + 1) + 2 * n - 2, 2 * n - 2)));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mK > 2 * mN - 4) {
      ++mN;
      mK = 0;
    }
    // Clear the Hilbert series denominator (1-t)^(2n-2).
    Z sum = Z.ZERO;
    for (int j = 0; j <= mK; ++j) {
      sum = sum.signedAdd((j & 1) == 0, Binomial.binomial(2 * mN - 2, j).multiply(dimension(mN, mK - j)));
    }
    return sum;
  }
}
