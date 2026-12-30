package irvine.oeis.a284;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A284989 Triangle T(n,k) read by rows: the number of n X n {0,1} matrices with trace k where each row sum and each column sum is 2.
 * @author Gregory Morse
 */
public class A284989 extends Sequence0 {

  private final int mSum;
  private final Map<String, Z[]> mCounts = new HashMap<>();
  private Z[] mRow = {};
  private int mK = 0;

  /**
   * Construct a triangle with the specified common margin.
   * @param sum row and column sum
   */
  protected A284989(final int sum) {
    mSum = sum;
  }

  /** Construct the sequence. */
  public A284989() {
    this(2);
  }

  // Group columns by remaining sum, separately before and after the diagonal.
  private void distribute(final int[] bins, final int k, final int left, final int trace, final Z ways, final Z[] counts, final int diagonal) {
    if (left == 0) {
      ++bins[diagonal];
      final Z[] tail = count(bins);
      --bins[diagonal];
      for (int j = 0; j < tail.length; ++j) {
        counts[j + trace] = counts[j + trace].add(tail[j].multiply(ways));
      }
    } else if (k < bins.length) {
      final int size = bins[k];
      final int limit = k == mSum + 1 ? 0 : Math.min(size, left);
      for (int i = 0; i <= limit; ++i) {
        bins[k] -= i;
        bins[k - 1] += i;
        distribute(bins, k + 1, left - i, trace, ways.multiply(Binomial.binomial(size, i)), counts, diagonal);
        bins[k - 1] -= i;
        bins[k] += i;
      }
    }
  }

  private Z[] count(final int[] bins) {
    final String key = Arrays.toString(bins);
    final Z[] cached = mCounts.get(key);
    if (cached != null) {
      return cached;
    }
    final int start = mSum + 1;
    int rows = 0;
    int d = mSum;
    for (int j = mSum; j >= 0; --j) {
      rows += bins[start + j];
      if (bins[start + j] != 0) {
        d = j;
      }
    }
    final Z[] counts = new Z[rows + 1];
    Arrays.fill(counts, Z.ZERO);
    if (rows == 0) {
      counts[0] = Z.ONE;
    } else {
      // Simultaneously permute remaining rows and columns to put a column
      // needing d ones first. Keep it out of the off-diagonal choices.
      --bins[start + d];
      for (int bit = 0; bit <= Math.min(1, d); ++bit) {
        distribute(bins, 1, mSum - bit, bit, Z.ONE, counts, d - bit);
      }
      ++bins[start + d];
    }
    mCounts.put(key, counts);
    return counts;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final int[] bins = new int[2 * (mSum + 1)];
      bins[bins.length - 1] = mK;
      mCounts.clear();
      mRow = count(bins);
      mK = 0;
    }
    return mRow[mK++];
  }
}
