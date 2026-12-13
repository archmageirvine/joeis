package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A340561 Square array T(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where T(n,k) = sqrt( Product_{a=1..n-1} Product_{b=1..k-1} (4*sin(a*Pi/n)^2 + 4*cos(b*Pi/k)^2) ).
 * @author Gregory Morse
 */
public class A340561 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A340561() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return TrigonometricRootProducts.sums(n, Spectrum.CIRCLE_SIN, k, Spectrum.CIRCLE_COS, 0).sqrt();
  }
}
