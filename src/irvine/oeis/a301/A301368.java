package irvine.oeis.a301;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * A301368 Regular triangle where T(n,k) is the number of binary enriched p-trees of weight n with k leaves.
 * @author Gregory Morse
 */
public class A301368 extends A301364 {

  @Override
  protected Polynomial<Z> trees(final int n) {
    Polynomial<Z> count = RING.x();
    for (int k = 1; k <= n / 2; ++k) {
      count = RING.add(count, RING.multiply(row(k), row(n - k)));
    }
    return count;
  }
}
