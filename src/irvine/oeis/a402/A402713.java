package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402713 Number of live cells in Conway's Game of Life starting with the Gosper glider gun at generation n.
 * @author Sean A. Irvine
 */
public class A402713 extends Sequence0 {

  private final long[] mA = {31, 34, 38, 43, 46, 39, 46, 43, 56, 37, 43, 45, 49, 50, 51, 37, 39, 42, 48, 49, 49, 49, 44, 55, 38, 45, 42, 42, 45, 43};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN >= mA.length) {
      mN = 0;
    }
    mA[mN] += 5;
    return Z.valueOf(mA[mN]);
  }
}
