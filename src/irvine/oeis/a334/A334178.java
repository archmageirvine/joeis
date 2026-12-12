package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A334178 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where T(n,k) = 2^n * sqrt(Resultant(U_{2*n}(x/2), T_{k}(i*x/2))), where T_n(x) is a Chebyshev polynomial of the first kind, U_n(x) is a Chebyshev polynomial of the second kind and i = sqrt(-1).
 * @author Gregory Morse
 */
public class A334178 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A334178() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return k == 0 ? Z.ONE.shiftLeft(n)
      : TrigonometricRootProducts.sums(n, Spectrum.ODD_COS, k / 2, (k & 1) == 1 ? Spectrum.ODD_SIN : Spectrum.HALF_TWISTED, 0);
  }
}
