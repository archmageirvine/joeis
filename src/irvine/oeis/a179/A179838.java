package irvine.oeis.a179;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.Triangle;

/**
 * A179838 Triangle T(n,k) read by rows: the coefficient [x^k] of the product_{s=1..n} (x+64*cos(s*Pi/(2n+1))^6), 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A179838 extends Triangle {

  private int mN = -1;
  private Polynomial<Z> mRow;

  @Override
  protected Z compute(final int n, final int k) {
    if (mN != n) {
      mRow = TrigonometricRootProducts.powerProduct(n, Spectrum.ODD_COS, 3);
      mN = n;
    }
    return mRow.coeff(k);
  }
}
