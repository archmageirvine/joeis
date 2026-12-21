package irvine.oeis.a400;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400063 allocated for Gerhard Kirchner.
 * @author Sean A. Irvine
 */
public class A400063 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mX = Z.ZERO;
  private Z mY = Z.ZERO;
  private Z mSum = Z.ZERO;
  private long mN = -1;

  @Override
  public Z next() {
    final long m = ++mN % 3;
    final long dx = m == 0 ? 2 : -1;
    final long dy = m == 0 ? 0 : (m == 1 ? 1 : -1);
    Z x;
    Z y;
    Z ar;
    Z lg = Z.ZERO;
    do {
      lg = lg.add(1);
      x = mX.add(lg.multiply(dx));
      y = mY.add(lg.multiply(dy));
      ar = x.multiply(x).add(y.multiply(y).multiply(3)).divide(4);
    } while (ar.isZero() || mSeen.contains(ar));
    mSeen.add(ar);
    mX = x;
    mY = y;
    mSum = mSum.add(lg);
    return mSum;
  }
}
