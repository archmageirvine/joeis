package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.VincularCompositionCounts;

/**
 * A189076 Number of compositions of n that avoid the pattern 23-1.
 * @author Gregory Morse
 */
public class A189076 extends Sequence0 {

  private Z[] mCounts = new Z[0];
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = VincularCompositionCounts.avoidance(mN + 31, true);
    }
    return mCounts[mN];
  }
}
