package irvine.oeis.a403;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403298 allocated for Vincenzo M. Franchino.
 * @author Sean A. Irvine
 */
public class A403298 extends Sequence0 {

  private long mN = -1;
  private Z mA = Z.ONE;
  private final HashSet<Z> mSeen = new HashSet<>();
  {
    mSeen.add(Z.ONE);
  }

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.valueOf(mN);
    }
    if (mA.isOdd()) {
      final Z t = mA.subtract(mN);
      if (t.signum() > 0 && mSeen.add(t)) {
        mA = t;
        return t;
      }
      mA = mA.add(mN);
      mSeen.add(mA);
      return mA;
    } else {
      final Z t = mA.subtract(mN);
      if (mSeen.add(t)) {
        mA = t;
        return t;
      }
      mA = mA.add(mN);
      mSeen.add(mA);
      return mA;
    }
  }
}
