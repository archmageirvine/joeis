package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.a396.A396080;

/**
 * A399985 Number of trees with total node weight n where nodes have positive integer weights and no adjacent nodes have the same weight.
 * @author Sean A. Irvine
 */
public class A399985 extends A396080 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z rooted = super.next();
    ++mN;
    // Each marked edge has two orientations and distinct endpoint weights.
    Z edges = Z.ZERO;
    for (int k = 1; k < mN; ++k) {
      edges = edges.add(count(k, 0).multiply(count(mN - k, 0)));
      for (int j = 1; j <= Math.min(k, mN - k); ++j) {
        edges = edges.subtract(count(k, j).multiply(count(mN - k, j)));
      }
    }
    return rooted.subtract(edges.divide2());
  }
}
