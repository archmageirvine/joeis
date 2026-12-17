package irvine.oeis.a403;

import java.util.HashSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403297 allocated for Sungwoo Cho.
 * @author Sean A. Irvine
 */
public class A403297 extends Sequence1 {

  private Z mA = null;
  private final HashSet<Long> mUsed = new HashSet<>();
  private long mLeastUnused = 2;
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mA == null) {
      mA = Z.ONE;
      return Z.ONE;
    }
    while (mUsed.remove(mLeastUnused)) {
      ++mLeastUnused;
    }
    mA = mA.add(mN);
    long k = mLeastUnused;
    while (true) {
      if (Predicates.SQUARE.is(mA.add(k)) && mUsed.add(k)) {
        mA = Z.valueOf(k);
        return mA;
      }
      ++k;
    }
  }
}
