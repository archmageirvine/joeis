package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.Arrays;

/**
 * A326850 Number of strict integer partitions of n whose maximum part divides n.
 * @author Gregory Morse
 */
public class A326850 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = new Z[0];

  private void compute(final int limit) {
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    final Z[] ways = mCounts.clone();
    ways[0] = Z.ONE;
    for (int max = 1; max <= limit; ++max) {
      // Prior to inserting max, ways counts subsets of 1, ..., max - 1.
      for (int n = max; n <= limit; n += max) {
        mCounts[n] = mCounts[n].add(ways[n - max]);
      }
      for (int n = limit; n >= max; --n) {
        ways[n] = ways[n].add(ways[n - max]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      compute(Math.max(8, 2 * mN));
    }
    return mCounts[mN];
  }
}
