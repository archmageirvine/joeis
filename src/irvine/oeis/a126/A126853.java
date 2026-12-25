package irvine.oeis.a126;

import irvine.math.polynomial.BernoulliTransforms;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A126853 Table read by antidiagonals: B(n,m) is the numerator of the Bernoulli polynomial of order m and degree n evaluated at x=0.
 * @author Gregory Morse
 */
public class A126853 extends Triangle {

  private final BernoulliTransforms mTable = new BernoulliTransforms(1);

  @Override
  protected Z compute(final int n, final int k) {
    return mTable.generalized(n - k, k).num();
  }
}
