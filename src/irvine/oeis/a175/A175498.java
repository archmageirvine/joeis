package irvine.oeis.a175;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175498 a(1)=1. a(n) = the smallest positive integer not occurring earlier such that a(n)-a(n-1) doesn't equal a(k)-a(k-1) for any k with 2 &lt;= k &lt;= n-1.
 * @author Sean A. Irvine
 */
public class A175498 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private final HashSet<Z> mDifferences = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mLast = null;

  @Override
  public Z next() {
    while (mUsed.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    Z t = mLeast;
    while (mUsed.contains(t) || (mLast != null && !mDifferences.add(t.subtract(mLast)))) {
      t = t.add(1);
    }
    mUsed.add(t);
    mLast = t;
    return t;
  }
}
