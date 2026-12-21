package irvine.oeis.a301;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * A301365 Regular triangle where T(n,k) is the number of strict trees of weight n with k leaves.
 * @author Gregory Morse
 */
public class A301365 extends A301364 {

  @Override
  protected Polynomial<Z> trees(final int n) {
    return RING.add(RING.x(), forests(n, n - 1, true));
  }
}
