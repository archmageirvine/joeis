package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A340430 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where T(n,k) = 4^(2*n*k) * Product_{a=1..n} Product_{b=1..k} (1 - cos(a*Pi/(2*n+1))^2 * cos(b*Pi/(2*k+1))^2).
 * @author Gregory Morse
 */
public class A340430 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A340430() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return TrigonometricRootProducts.products(n, Spectrum.ODD_COS, k, Spectrum.ODD_COS, -1);
  }
}
