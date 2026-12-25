package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.triangle.LabeledBlockProfiles;

/**
 * A131623 Number of blocks in all partitions of n-set with distinct block sizes.
 * @author Gregory Morse
 */
public class A131623 extends Sequence1 {

  private final LabeledBlockProfiles mCounts = new LabeledBlockProfiles(LabeledBlockProfiles.Mode.DISTINCT);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final int max = (Functions.SQRT.i(8L * mN + 1) - 1) / 2;
    Z total = Z.ZERO;
    for (int k = 1; k <= max; ++k) {
      total = total.add(mCounts.count(mN, k, mN).multiply(k));
    }
    return total;
  }
}
