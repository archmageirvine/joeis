package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a061.A061641;

/**
 * A402213 Number of integers k in 1..10^n that do not occur in the Collatz trajectory of any smaller positive integer.
 * @author Sean A. Irvine
 */
public class A402213 extends Sequence1 {

  private final Sequence mS = new A061641();
  private Z mA = mS.next();
  private Z mLim = null;
  private long mCount = 0;

  @Override
  public Z next() {
    mLim = mLim == null ? Z.ONE : mLim.multiply(10);
    while (mA.compareTo(mLim) < 0) {
      ++mCount;
      mA = mS.next();
    }
    return Z.valueOf(mCount);
  }
}
