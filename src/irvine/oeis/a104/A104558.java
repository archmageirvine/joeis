package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A104558 Triangle, read by rows, equal to the matrix inverse of A104557 and related to Laguerre polynomials.
 * @author Gregory Morse
 */
public class A104558 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    final int d = n - k;
    final Z term = Functions.FACTORIAL.z(d).multiply(Binomial.binomial(1 + n / 2, k + 1 - (n + 1) / 2))
      .multiply(Binomial.binomial((n + 1) / 2, k - n / 2));
    return (d & 1) == 0 ? term : term.negate();
  }
}
