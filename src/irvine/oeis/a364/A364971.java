package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import irvine.oeis.triangle.LabeledBlockCounts;

/**
 * A364971 Number T(n,k) of partitions of [n] for which the difference between the longest and the shortest block size is k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,n-2), read by rows.
 * @author Gregory Morse
 */
public class A364971 extends BaseTriangle {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();

  /** Construct the sequence. */
  public A364971() {
    super(0, 0, 0, n -> Math.max(1, n - 1));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.gap(n, k);
  }
}
