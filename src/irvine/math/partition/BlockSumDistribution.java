package irvine.math.partition;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Count set partitions by the number of different sums of their blocks.
 * @author Gregory Morse
 */
public final class BlockSumDistribution {

  private final int[] mParts;
  private final int[] mSums;
  private final Z[] mCounts;
  private Z mDistinct = Z.ZERO;

  /**
   * Enumerate partitions of a set of weighted elements.
   * @param parts element weights
   */
  public BlockSumDistribution(final int[] parts) {
    mParts = parts;
    mSums = new int[parts.length];
    mCounts = new Z[parts.length + 1];
    Arrays.fill(mCounts, Z.ZERO);
    count(0, 0);
  }

  private void count(final int pos, final int size) {
    if (pos == mParts.length) {
      final int k = (int) Arrays.stream(mSums, 0, size).distinct().count();
      mCounts[k] = mCounts[k].add(1);
      if (k == size) {
        mDistinct = mDistinct.add(1);
      }
      return;
    }
    // Insert the next element in any existing block or start one new block.
    for (int j = 0; j <= size; ++j) {
      mSums[j] += mParts[pos];
      count(pos + 1, Math.max(size, j + 1));
      mSums[j] -= mParts[pos];
    }
  }

  /** Distribution indexed by number of different sums. */
  public Z[] counts() {
    return mCounts.clone();
  }

  /** Number of partitions with all sums equal. */
  public Z equal() {
    return mParts.length == 0 ? Z.ONE : mCounts[1];
  }

  /** Number of partitions with pairwise distinct sums. */
  public Z distinct() {
    return mDistinct;
  }
}
