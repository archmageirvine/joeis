package irvine.oeis.a401;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A401971 allocated for Kousha Talebian.
 * @author Sean A. Irvine
 */
public class A401971 extends Sequence0 {

  private final Map<Z, Long> mLastSeen = new HashMap<>();
  private long mN = -1;
  private Z mX = Z.ZERO;

  @Override
  public Z next() {
    ++mN;
    final long gap = mN - mLastSeen.getOrDefault(mX, mN);
    mLastSeen.put(mX, mN);
    final Z result = mX;
    mX = mX.subtract(Z.valueOf(gap)).abs();
    return result;
  }
}
