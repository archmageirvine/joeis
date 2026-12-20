package irvine.oeis.a035;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A035334 a(n) = smallest number which is not the sum of exactly 1 or a(n-1) earlier terms.
 * @author Sean A. Irvine
 */
public class A035334 extends Sequence1 {

  private final TreeSet<Long> mTerms = new TreeSet<>();
  private long mCount;
  private long mLeastUnused = 1;

  private long find() {
    if (mCount <= 1 || mLeastUnused < mCount) {
      return mLeastUnused;
    }
    // Subtract 1 from each summand. Any solution with at most mCount
    // positive differences can be padded with zeros, since 1 is a term.
    final long[] coins = mTerms.tailSet(2L).stream().mapToLong(t -> t - 1).toArray();
    final LongDynamicLongArray min = new LongDynamicLongArray();
    for (long d = 1; ; ++d) {
      long best = d; // 2 - 1 = 1
      for (final long c : coins) {
        if (c > d) {
          break;
        }
        best = Math.min(best, 1 + min.get(d - c));
      }
      min.set(d, best);
      if (best > mCount && !mTerms.contains(mCount + d)) {
        return mCount + d;
      }
    }
  }

  @Override
  public Z next() {
    mCount = find();
    mTerms.add(mCount);
    while (mTerms.contains(mLeastUnused)) {
      ++mLeastUnused;
    }
    return Z.valueOf(mCount);
  }
}
