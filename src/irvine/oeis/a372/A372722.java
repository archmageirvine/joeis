package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.triangle.LabeledBlockCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A372722 Number T(n,k) of partitions of [n] having exactly k blocks of maximal size; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A372722 extends Triangle {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.extremeMultiplicity(n, k, false);
  }
}
