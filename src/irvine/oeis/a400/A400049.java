package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A400049 x-coordinate of the endpoint of the walk on the square lattice encoded by the binary expansion of n.
 * @author Sean A. Irvine
 */
public class A400049 extends Sequence0 {

  private long mN = -1;
  private long mLim = 1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.NEG_ONE;
    }
    if (mN >= mLim) {
      mLim *= 2;
    }
    int x = 0;
    int dx = 0;
    int dy = 1;
    for (long t = mLim >>> 1; t > 0; t >>>= 1) {
      final int dt = dx;
      if ((mN & t) == 0) {
        dx = -dy;
        dy = dt;
      } else {
        dx = dy;
        dy = -dt;
      }
      x += dx;
    }
    return Z.valueOf(x);
  }
}
