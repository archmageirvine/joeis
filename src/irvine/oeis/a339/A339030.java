package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.triangle.LabeledBlockCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A339030 T(n, k) = Sum_{p in P(n, k)} card(p), where P(n, k) is the set of set partitions of {1,2,...,n} where the largest block has size k and card(p) is the number of blocks of p. Triangle T(n, k) for 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A339030 extends Triangle {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.blocksAtMaximum(n, k);
  }
}
