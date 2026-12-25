package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.triangle.LabeledBlockCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A327884 Number T(n,k) of set partitions of [n] such that at least one of the block sizes is k or k=0; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A327884 extends Triangle {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.presence(n, k);
  }
}
