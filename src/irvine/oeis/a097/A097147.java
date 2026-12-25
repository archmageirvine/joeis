package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.triangle.LabeledBlockCounts;

/**
 * A097147 Total sum of minimum block sizes in all partitions of n-set.
 * @author Gregory Morse
 */
public class A097147 extends Sequence1 {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      total = total.add(mCounts.lower(mN, k));
    }
    return total;
  }
}
