package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.triangle.SpanBlockCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A276890 Number A(n,k) of ordered set partitions of [n] such that for each block b the smallest integer interval containing b has at most k elements; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A276890 extends Triangle {

  private final SpanBlockCounts mCounts = new SpanBlockCounts(true);

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.atMost(k, n - k);
  }
}
