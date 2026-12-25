package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.LabeledBlockCounts;

/**
 * A350175 Sum of the distinct block sizes over all partitions of [n].
 * @author Gregory Morse
 */
public class A350175 extends Sequence0 {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      total = total.add(mCounts.presence(mN, k).multiply(k));
    }
    return total;
  }
}
