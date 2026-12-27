package irvine.oeis.a007;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * A007168 Number of P-graphs with 2n edges.
 * @author Sean A. Irvine
 */
public class A007168 extends A007166 {

  /** Construct the sequence. */
  public A007168() {
    super(1);
  }

  @Override
  protected Z select(final Polynomial<Z> s, final Polynomial<Z> b, final int n) {
    return product(s, 2 * n).coeff(2 * n);
  }
}
