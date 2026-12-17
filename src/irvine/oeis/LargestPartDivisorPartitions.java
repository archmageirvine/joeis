package irvine.oeis;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Partitions in which every part divides the largest part.
 * @author Gregory Morse
 */
public class LargestPartDivisorPartitions extends Sequence0 {

  private final boolean mStrict;
  private final int mMin;
  private int mN = -1;
  private Z[] mCounts = {Z.ONE};

  /**
   * Construct the sequence.
   * @param strict require distinct parts
   * @param min minimum allowed part
   */
  protected LargestPartDivisorPartitions(final boolean strict, final int min) {
    mStrict = strict;
    mMin = min;
  }

  private void expand(final int limit) {
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
    // Remove one copy of the largest part k and form the remaining
    // partition from its divisors, excluding k in the strict case.
    for (int k = mMin; k <= limit; ++k) {
      final Z[] row = new Z[limit - k + 1];
      Arrays.fill(row, Z.ZERO);
      row[0] = Z.ONE;
      for (final Z d : Jaguar.factor(k).divisors()) {
        final int v = d.intValue();
        if (v >= mMin && v < row.length) {
          if (!mStrict) {
            PartDivisorPartitions.addUnrestricted(row, v);
          } else if (v < k) {
            for (int j = row.length - 1; j >= v; --j) {
              row[j] = row[j].add(row[j - v]);
            }
          }
        }
      }
      for (int j = 0; j < row.length; ++j) {
        mCounts[k + j] = mCounts[k + j].add(row[j]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      expand(2 * mN - 1);
    }
    return mCounts[mN];
  }
}
