package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import irvine.oeis.triangle.LabeledBlockCounts;

/**
 * A355144 Number T(n,k) of partitions of [n] having exactly k blocks of size at least three; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=floor(n/3), read by rows.
 * @author Gregory Morse
 */
public class A355144 extends BaseTriangle {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();

  /** Construct the sequence. */
  public A355144() {
    super(0, 0, 0, n -> n / 3 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.largeBlockMultiplicity(n, k);
  }
}
