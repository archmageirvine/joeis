package irvine.oeis.a400;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400063 With a(1)=1, a(n) is the length of a path P(0)-P(1)-..-P(n) on a plane such that, coming from P(k-1), 0&lt;k&lt;n, a 120 degree left turn is taken in P(k) and, using d(k) as the distance between P(k) and P(0), a(k)-a(k-1) is the least possible step with d(n)&lt;&gt;d(k) for any k&lt;n.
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
