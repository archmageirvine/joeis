package irvine.oeis.a375;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A375405 Number of integer partitions of n with a repeated part other than the least.
 * @author Gregory Morse
 */
public class A375405 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = {Z.ZERO};

  private void extend(final int limit) {
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    final Z[] distinct = new Z[limit + 1];
    Arrays.fill(distinct, Z.ZERO);
    distinct[0] = Z.ONE;
    // In the complement only the smallest part k may repeat.
    for (int k = limit; k > 0; --k) {
      final Z[] least = distinct.clone();
      for (int j = k; j <= limit; ++j) {
        mCounts[j] = mCounts[j].add(least[j - k]);
        least[j] = least[j].add(least[j - k]);
      }
      for (int j = limit; j >= k; --j) {
        distinct[j] = distinct[j].add(distinct[j - k]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      extend(2 * mN);
    }
    return mN == 0 ? Z.ZERO : Functions.PARTITIONS.z(mN).subtract(mCounts[mN]);
  }
}
