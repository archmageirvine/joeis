package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A368235 Triangle read by rows: n-th row polynomial equals the numerator of the rational function (-1)^n*f(x) * (d/dx)^n (1/f(x)), where f(x) = sqrt(x + x^2).
 * @author Gregory Morse
 */
public class A368235 extends Triangle {

  @Override
  public Z compute(final int n, final int k) {
    final long m = n - k;
    return Functions.FACTORIAL.z(n).multiply(Binomial.binomial(n, k))
      .multiply(Binomial.binomial(2 * m, m)).shiftLeft(2L * k - n);
  }
}
