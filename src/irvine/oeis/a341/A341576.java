package irvine.oeis.a341;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A341576 a(n) = Sum_{k=0..n} U_k((n-k)/2) where U_n(x) is a Chebyshev polynomial of the 2nd kind.
 * @author Gregory Morse
 */
public class A341576 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      total = total.add(OrthogonalPolynomialValues.dilatedSecond(k, mN - k));
    }
    return total;
  }
}
