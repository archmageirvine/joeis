package irvine.oeis.a084;

import irvine.math.graph.SemidefiniteAdjacency;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A084553 Number of n X n symmetric positive semi-definite matrices with 2's on the main diagonal and -1's and 0's elsewhere.
 * @author Sean A. Irvine
 */
public class A084553 extends A084552 {

  @Override
  protected boolean is(final DefaultMatrix<Q> m) {
    return SemidefiniteAdjacency.is(m);
  }

  @Override
  public Z next() {
    ++mN;
    // The all-ones vector gives 2n - 2*edges >= 0.
    Z sum = Z.ZERO;
    for (final Z count : SemidefiniteAdjacency.counts(mN, Q.NEG_ONE, Math.min(mN, mN * (mN - 1) / 2), this::is)) {
      sum = sum.add(count);
    }
    return sum;
  }
}
