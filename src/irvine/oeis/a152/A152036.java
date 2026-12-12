package irvine.oeis.a152;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.Triangle;

/**
 * A152036 Triangular product sequence based 2^n times the Fibonacci version and 4 replaced with m: t(m,n)=2^n*Product[(1 + m*Cos[k*Pi/n]^2), {k, 1, Floor[(n - 1)/2]}].
 * @author Gregory Morse
 */
public class A152036 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return TrigonometricRootProducts.evaluate(k, Spectrum.DISTINCT_SIN, Polynomial.create(4 + 4L * n, -n))
      .shiftLeft(k == 0 ? 0 : 2 - (k & 1));
  }
}
