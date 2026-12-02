package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts permutations with bounded displacement.
 * @author Gregory Morse
 */
public class BandedPermutation extends Sequence0 {

  private final int mFull;
  private final int mBoundary;
  private Z[] mCounts;

  /**
   * Count permutations p with i - left &lt;= p(i) &lt;= i + right.
   * @param left maximum displacement to the left
   * @param right maximum displacement to the right
   */
  protected BandedPermutation(final int left, final int right) {
    mBoundary = (1 << left) - 1;
    mCounts = new Z[1 << (left + right)];
    mCounts[mBoundary] = Z.ONE;
    mFull = 2 * mCounts.length - 1;
  }

  private static void add(final Z[] next, final int mask, final Z count) {
    next[mask] = next[mask] == null ? count : next[mask].add(count);
  }

  @Override
  public Z next() {
    final Z result = mCounts[mBoundary];
    final Z[] next = new Z[mCounts.length];
    for (int mask = 0; mask < mCounts.length; ++mask) {
      final Z count = mCounts[mask];
      if (count != null) {
        if ((mask & 1) == 0) {
          // The column leaving the band must be used now.
          add(next, mask >>> 1, count);
        } else {
          for (int free = mFull ^ mask; free != 0; free &= free - 1) {
            add(next, (mask | (free & -free)) >>> 1, count);
          }
        }
      }
    }
    // At a finite right boundary only the state with no future column used contributes.
    mCounts = next;
    return result;
  }
}
