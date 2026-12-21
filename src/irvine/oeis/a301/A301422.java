package irvine.oeis.a301;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * A301422 Regular triangle where T(n,k) is the number of r-trees of size n with k leaves.
 * @author Gregory Morse
 */
public class A301422 extends A301364 {

  @Override
  protected Polynomial<Z> trees(final int n) {
    return n == 1 ? RING.x() : forests(n - 1, n - 1, false);
  }
}
