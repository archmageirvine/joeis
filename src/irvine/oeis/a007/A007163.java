package irvine.oeis.a007;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * A007163 Number of P-graphs with vertical symmetry.
 * @author Sean A. Irvine
 */
public class A007163 extends A007161 {

  {
    setOffset(1);
  }

  @Override
  protected Z select(final Polynomial<Z> c, final Polynomial<Z> d, final int n) {
    // d^2 / (1 - d^2) = d(c - x + d).
    return RING.multiply(d, RING.add(RING.subtract(c, RING.x()), d), 2 * n).coeff(2 * n);
  }
}
