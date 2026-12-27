package irvine.oeis.a390;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A390092 Number of integer partitions of n such that the least part plus the greatest part is odd.
 * @author Gregory Morse
 */
public class A390092 extends Sequence1 {

  private int mN;
  private Z[] mCounts = {Z.ZERO};

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = new Z[2 * mN];
      Arrays.fill(mCounts, Z.ZERO);
      // Track the parity of the least part while adjoining a largest part.
      final Z[][] least = new Z[2][mCounts.length];
      for (final Z[] row : least) {
        Arrays.fill(row, Z.ZERO);
      }
      for (int k = 1; k < mCounts.length; ++k) {
        least[k & 1][k] = least[k & 1][k].add(1);
        for (int i = k + 1; i < mCounts.length; ++i) {
          mCounts[i] = mCounts[i].add(least[1 - (k & 1)][i - k]);
          for (final Z[] row : least) {
            row[i] = row[i].add(row[i - k]);
          }
        }
      }
    }
    return mCounts[mN];
  }
}
