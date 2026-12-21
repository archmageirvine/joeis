package irvine.oeis.a403;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403298 a(0) = 0, a(1) = 1; for n &gt;= 2, if a(n-1) is odd, a(n) = a(n-1) - n if that is positive and not already in the sequence, otherwise a(n) = a(n-1) + n; if a(n-1) is even, a(n) = a(n-1) - n if that is not already in the sequence, otherwise a(n) = a(n-1) + n.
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
