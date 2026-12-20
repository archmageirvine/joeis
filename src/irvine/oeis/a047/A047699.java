package irvine.oeis.a047;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A047699 a(0) = 0; for n &gt;= 0, a(n+1) = a(n) + x where x is the smallest nonnegative number that is not equal to a(i) +- a(k) for any 0 &lt;= i &lt;= n, 0 &lt;= k &lt;= n.
 * @author Sean A. Irvine
 */
public class A047699 extends Sequence0 {

  private final HashSet<Z> mForbidden = new HashSet<>();
  private final ArrayList<Z> mTerms = new ArrayList<>();
  private Z mLeast = Z.ONE;
  private Z mLast = Z.ZERO;

  @Override
  public Z next() {
    if (!mTerms.isEmpty()) {
      while (mForbidden.remove(mLeast)) {
        mLeast = mLeast.add(1);
      }
      mLast = mLast.add(mLeast);
      for (final Z t : mTerms) {
        mForbidden.add(mLast.add(t));
        mForbidden.add(mLast.subtract(t));
      }
      mForbidden.add(mLast.multiply2());
    }
    mTerms.add(mLast);
    return mLast;
  }
}
