package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A340475 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where T(n,k) = Product_{a=1..n} Product_{b=1..k} (4*sin(a*Pi/(2*n+1))^2 + 4*sin(b*Pi/(2*k+1))^2).
 * @author Gregory Morse
 */
public class A340475 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A340475() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return TrigonometricRootProducts.sums(n, Spectrum.ODD_SIN, k, Spectrum.ODD_SIN, 0);
  }
}
