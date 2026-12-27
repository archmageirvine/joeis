package irvine.oeis.a188;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.VincularCompositionCounts;

/**
 * A188900 Number of compositions of n that avoid the pattern 12-3.
 * @author Gregory Morse
 */
public class A188900 extends Sequence0 {

  private Z[] mCounts = new Z[0];
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = VincularCompositionCounts.avoidance(mN + 31, false);
    }
    return mCounts[mN];
  }
}
