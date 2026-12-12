package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A341739 Square array T(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where T(n,k) = Product_{a=1..n-1} Product_{b=1..k} (4*sin(a*Pi/n)^2 + 4*sin((2*b-1)*Pi/(2*k))^2).
 * @author Gregory Morse
 */
public class A341739 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A341739() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return TrigonometricRootProducts.sums(n, Spectrum.CIRCLE_SIN, k, Spectrum.TWISTED_SIN, 0);
  }
}
