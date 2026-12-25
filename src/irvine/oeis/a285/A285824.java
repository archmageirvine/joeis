package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.triangle.LabeledBlockProfiles;
import irvine.oeis.triangle.Triangle;

/**
 * A285824 Number T(n,k) of ordered set partitions of [n] into k blocks such that equal-sized blocks are ordered with increasing least elements; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A285824 extends Triangle {

  private final LabeledBlockProfiles mCounts = new LabeledBlockProfiles(LabeledBlockProfiles.Mode.ORDERED);

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.count(n, k, n);
  }
}
