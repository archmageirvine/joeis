package irvine.oeis.a064;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A064572 Number of ways to partition n into parts which are all powers of some integer k.
 * @author Sean A. Irvine
 */
public class A064572 extends Sequence1 {

  private final List<List<Z>> mCounts = new ArrayList<>();
  private Z mSum = Z.ZERO;
  private int mN = 0;

  protected boolean include(final int k) {
    return true;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    mCounts.add(new ArrayList<>(List.of(Z.ONE)));
    // For base k the count changes only at multiples of k. Dividing all
    // parts by k counts exactly the new partitions (those with no ones).
    for (int k = 2; k <= mN; ++k) {
      if (mN % k == 0 && include(k)) {
        final List<Z> counts = mCounts.get(k - 2);
        final Z increment = counts.get(mN / k / k);
        counts.add(counts.get(counts.size() - 1).add(increment));
        mSum = mSum.add(increment);
      }
    }
    return mSum;
  }
}
