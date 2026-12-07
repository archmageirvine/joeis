package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402870 allocated for Bernard Schott.
 * @author Sean A. Irvine
 */
public class A402870 extends Sequence1 {

  private long mN = 0;
  private long mLim = 10;

  @Override
  public Z next() {
    if (++mN == mLim) {
      mLim *= 10;
    }
    long m = mN;
    for (long r = 5, s = 10; s < mLim; s *= 10, r *= 10) {
      m = ((m + r) / s) * s;
    }
    return Z.valueOf(m);
  }
}
