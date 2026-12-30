package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntPredicate;

import irvine.math.z.Z;

/**
 * Counts partitions over allowed part sizes with a fixed maximum number of parts.
 * @author Gregory Morse
 */
public class LimitedPartCountPartitions extends AbstractSequence {
  private final int mCount;
  private final int mMinimum;
  private final IntPredicate mAllowed;
  private final boolean mDistinct;
  private Z[] mTerms = new Z[0];
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first integer to partition
   * @param minimum minimum number of parts
   * @param maximum maximum number of parts
   * @param allowed allowed part sizes
   * @param distinct whether the part sizes must be distinct
   */
  public LimitedPartCountPartitions(final int offset, final int minimum, final int maximum,
                                    final IntPredicate allowed, final boolean distinct) {
    super(offset);
    mN = offset - 1;
    mMinimum = minimum;
    mCount = maximum;
    mAllowed = allowed;
    mDistinct = distinct;
  }

  private void extend() {
    final int size = Math.max(16, Math.multiplyExact(mTerms.length, 2));
    final Z[][] rows = new Z[mCount + 1][size];
    for (final Z[] row : rows) {
      Arrays.fill(row, Z.ZERO);
    }
    rows[0][0] = Z.ONE;
    for (int p = 1; p < size; ++p) {
      if (mAllowed.test(p)) {
        for (int i = 1; i <= mCount; ++i) {
          final int k = mDistinct ? mCount + 1 - i : i;
          // The k parts are all at most p.
          final int limit = (int) Math.min(size - 1, (long) k * p);
          for (int n = p; n <= limit; ++n) {
            final Z ways = rows[k - 1][n - p];
            if (!ways.isZero()) {
              rows[k][n] = rows[k][n].add(ways);
            }
          }
        }
      }
    }
    mTerms = rows[mCount];
    for (int i = mMinimum; i < mCount; ++i) {
      for (int n = 0; n < size; ++n) {
        mTerms[n] = mTerms[n].add(rows[i][n]);
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    while (mN >= mTerms.length) {
      extend();
    }
    return mTerms[mN];
  }
}
