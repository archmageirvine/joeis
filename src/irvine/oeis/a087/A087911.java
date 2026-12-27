package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;
import irvine.util.string.StringUtils;

/**
 * A087911 Smallest prime p that is a palindrome in exactly n different bases 1 &lt;= b &lt; p.
 * @author Sean A. Irvine
 */
public class A087911 extends Sequence1 {

  private long mN = 0;
  private long mP = 1;
  private final LongDynamicLongArray mFirsts = new LongDynamicLongArray();
  private final boolean mVerbose = "true".equals(System.getProperty("oeis.verbose"));

  private long count(final long p) {
    long cnt = 1;
    for (long b = 2; b < p; ++b) {
      if (Predicates.PALINDROME.is(b, p)) {
        ++cnt;
      }
    }
    return cnt;
  }

  @Override
  public Z next() {
    ++mN;
    while (mFirsts.get(mN) == 0) {
      mP = Functions.NEXT_PRIME.l(mP);
      final long cnt = count(mP);
      if (mFirsts.get(cnt) == 0) {
        mFirsts.set(cnt, mP);
        if (mVerbose) {
          StringUtils.message("Solution for " + cnt + " is " + mP);
        }
      }
    }
    return Z.valueOf(mFirsts.get(mN));
  }
}
