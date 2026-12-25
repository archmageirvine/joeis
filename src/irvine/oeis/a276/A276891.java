package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.triangle.SpanBlockCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A276891 Number T(n,k) of ordered set partitions of [n] where k is minimal such that for each block b the smallest integer interval containing b has at most k elements; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A276891 extends Triangle {

  private final SpanBlockCounts mCounts = new SpanBlockCounts(true);

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.atMost(n, k).subtract(k == 0 ? Z.ZERO : mCounts.atMost(n, k - 1));
  }
}
