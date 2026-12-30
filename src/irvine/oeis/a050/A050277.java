package irvine.oeis.a050;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A050277 Integer part of denominators of nonzero terms in asymptotic expansion of the Riemann-Siegel Z-function.
 * @author Gregory Morse
 */
public class A050277 extends A050276 {

  @Override
  protected Z select(final Q q) {
    return q.den();
  }
}
