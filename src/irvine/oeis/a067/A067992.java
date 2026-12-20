package irvine.oeis.a067;

import java.util.HashSet;
import java.util.Set;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A067992 a(0)=1 and, for n &gt; 0, a(n) is the smallest positive integer such that the ratios min(a(k)/a(k-1), a(k-1)/a(k)) for 0 &lt; k &lt;= n are all distinct.
 * @author Sean A. Irvine
 */
public class A067992 extends Sequence0 {

  private final HashSet<Q> mRatios = new HashSet<>();

  private Z mLast = null;

  /**
   * Return the current set of ratios.
   * @return the ratios
   */
  public Set<Q> getRatios() {
    return mRatios;
  }

  @Override
  public Z next() {
    if (mLast == null) {
      mLast = Z.ONE;
    } else {
      Z k = Z.ONE;
      while (!mRatios.add(new Q(k.min(mLast), k.max(mLast)))) {
        k = k.add(1);
      }
      mLast = k;
    }
    return mLast;
  }
}
