package irvine.oeis.a389;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A389719 Number of partitions of n into parts where each part divides the largest part, and each part occurs at most twice if it is the largest part, and at most once otherwise.
 * @author Gregory Morse
 */
public class A389719 extends Sequence1 {

  private int mN = 0;
  private Z[] mCounts = {Z.ZERO};

  private void extend(final int limit) {
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    for (int k = 1; k <= limit; ++k) {
      // Reserve one largest part, then choose a subset of its divisors.
      final Z[] ways = new Z[limit - k + 1];
      Arrays.fill(ways, Z.ZERO);
      ways[0] = Z.ONE;
      for (final Z d : Jaguar.factor(k).divisors()) {
        final int part = d.intValueExact();
        for (int j = limit - k; j >= part; --j) {
          ways[j] = ways[j].add(ways[j - part]);
        }
      }
      for (int j = k; j <= limit; ++j) {
        mCounts[j] = mCounts[j].add(ways[j - k]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      extend(2 * mN);
    }
    return mCounts[mN];
  }
}
