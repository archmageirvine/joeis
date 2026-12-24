package irvine.oeis.a401;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A401971 a(0) = 0. For n &gt;= 0, if there exists an m &lt; n such that a(m) = a(n), take the largest such m and set a(n+1) = abs(a(n) - (n-m)); otherwise a(n+1) = a(n).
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
