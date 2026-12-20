package irvine.oeis.a004;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicBooleanArray;
import irvine.util.array.LongDynamicLongArray;

/**
 * A004210 "Magic" integers: a(n+1) is the smallest integer m such that there is no overlap between the sets {m, m-a(i), m+a(i): 1 &lt;= i &lt;= n} and {a(i), a(i)-a(j), a(i)+a(j): 1 &lt;= j &lt; i &lt;= n}.
 * @author Sean A. Irvine
 */
public class A004210 extends Sequence1 {

  private final LongDynamicLongArray mTerms = new LongDynamicLongArray();

  private final LongDynamicBooleanArray mUsed = new LongDynamicBooleanArray();
  private long mN = 0;

  private boolean isUsable(final long n) {
    if (mUsed.isSet(n)) {
      return false;
    }
    for (long k = 0; k < mTerms.length(); ++k) {
      final long vv = mTerms.get(k);
      if (mUsed.isSet(n - vv) || mUsed.isSet(n + vv)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (!isUsable(++mN)) {
      // do nothing
    }
    for (long k = 0; k < mTerms.length(); ++k) {
      final long vv = mTerms.get(k);
      mUsed.set(mN - vv);
      mUsed.set(mN + vv);
    }
    mTerms.set(mTerms.length(), mN);
    mUsed.set(mN);
    return Z.valueOf(mN);
  }
}
