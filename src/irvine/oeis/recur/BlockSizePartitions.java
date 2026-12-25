package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts of set partitions with a fixed restriction on allowed block sizes.
 * @author Gregory Morse
 */
public final class BlockSizePartitions {

  private final int mMin;
  private final int mMax;
  private final IntPredicate mAllowed;
  private final boolean mOrdered;
  private final List<Z> mCounts = new ArrayList<>(List.of(Z.ONE));

  /**
   * Construct the counts for a fixed subset of allowed block sizes.
   * @param min smallest permitted block size
   * @param max largest permitted block size
   * @param allowed additional condition for permitted block sizes
   * @param ordered whether blocks are arranged in a sequence
   */
  public BlockSizePartitions(final int min, final int max, final IntPredicate allowed, final boolean ordered) {
    mMin = min;
    mMax = max;
    mAllowed = allowed;
    mOrdered = ordered;
  }

  /**
   * Return the count for a given set size.
   * @param n number of elements
   * @return count of partitions
   */
  public Z count(final int n) {
    while (mCounts.size() <= n) {
      final int weight = mCounts.size();
      Z result = Z.ZERO;
      Z choose = Z.valueOf(mOrdered ? weight : 1);
      for (int k = 1; k <= Math.min(weight, mMax); ++k) {
        if (k >= mMin && mAllowed.test(k)) {
          result = result.add(choose.multiply(mCounts.get(weight - k)));
        }
        choose = choose.multiply(weight - k).divide(mOrdered ? k + 1L : k);
      }
      mCounts.add(result);
    }
    return mCounts.get(n);
  }

  /**
   * Count partitions with a bound on the largest block.
   * @param n number of elements
   * @param max largest permitted block size
   * @return count
   */
  public static Z atMost(final int n, final int max) {
    return max >= n ? Functions.BELL.z(n) : new BlockSizePartitions(1, max, k -> true, false).count(n);
  }
}
