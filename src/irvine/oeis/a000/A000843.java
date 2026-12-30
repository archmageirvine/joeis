package irvine.oeis.a000;

import irvine.math.graph.RegularCycleCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A000843 Number of quartic bicolored graphs on n unlabeled nodes admitting an automorphism exchanging the colors.
 * @author Gregory Morse
 */
public class A000843 extends Sequence1 {

  private final RegularCycleCounts mCounts = new RegularCycleCounts(true);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounts.count(++mN, 4);
  }
}
