package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A001190 Wedderburn-Etherington numbers: unlabeled binary rooted trees (every node has outdegree 0 or 2) with n endpoints (and 2n-1 nodes in all).
 * @author Sean A. Irvine
 */
public class A001190 extends CachedSequence {

  /** Construct the sequence. */
  public A001190() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return index;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k < n - k; ++k) {
      sum = sum.add(a(k).multiply(a(n - k)));
    }
    if ((n & 1) == 0) {
      final Z t = a(n / 2);
      sum = sum.add(t.multiply(t.add(1)).divide2());
    }
    return sum;
  }
}
