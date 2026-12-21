package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Distribution of the length of a ranked cycle of a permutation.
 * A missing cycle has length zero.
 * @author Gregory Morse
 */
public final class PermutationCycleRank {

  private final int mRank;
  private final boolean mShortest;
  private Z[][] mCounts = new Z[0][];

  /**
   * Construct the distribution.
   * @param rank one-based rank, or zero to tabulate totals for every rank
   * @param shortest true to rank from shortest to longest
   */
  public PermutationCycleRank(final int rank, final boolean shortest) {
    mRank = rank;
    mShortest = shortest;
  }

  // Mark cycles of length < k (shortest) or >= k (longest).
  // For the permutation EGF F with marker u, (1-x)F' is F times
  // u + (1-u)x^(k-1) or 1 + (u-1)x^(k-1), respectively.
  private void build(final int limit) {
    mCounts = new Z[limit + 1][limit + 2];
    final int ranks = mRank == 0 ? limit : mRank;
    final Z[][] a = new Z[limit + 1][ranks + 1];
    for (int n = 0; n <= limit; ++n) {
      Arrays.fill(mCounts[n], Z.ZERO);
      Arrays.fill(a[n], Z.ZERO);
      a[n][0] = Functions.FACTORIAL.z(n);
    }
    for (int k = 1; k <= limit + 1; ++k) {
      Z factor = Z.ONE;
      for (int n = 1; n <= limit; ++n) {
        if (n == k) {
          factor = a[n - 1][0];
        } else if (n > k) {
          factor = factor.multiply(n - 1).divide(n - k);
        }
        // a[n][j] counts permutations with at least j marked cycles.
        for (int j = 1; j <= Math.min(n, ranks); ++j) {
          final Z[] prev = a[n - 1];
          Z t = mShortest ? prev[j].multiply(n - 1).add(prev[j - 1]) : prev[j].multiply(n);
          if (n >= k) {
            final Z[] row = a[n - k];
            final Z delta = row[j - 1].subtract(row[j]).multiply(factor);
            t = mShortest ? t.subtract(delta) : t.add(delta);
          }
          a[n][j] = t;
        }
        if (mRank != 0) {
          mCounts[n][k] = a[n][mRank];
        } else if (k <= n + 1) {
          // Sum tail counts over thresholds. For shortest cycles subtract
          // from the number having at least j cycles (threshold n + 1).
          for (int j = 1; j <= n; ++j) {
            if (k <= n) {
              mCounts[n][j] = mShortest ? mCounts[n][j].subtract(a[n][j]) : mCounts[n][j].add(a[n][j]);
            } else if (mShortest) {
              mCounts[n][j] = mCounts[n][j].add(a[n][j].multiply(n));
            }
          }
        }
      }
    }
  }

  /**
   * Read a total from the table for all ranks.
   * @param n permutation size
   * @param rank cycle rank
   * @return total length
   */
  public Z entry(final int n, final int rank) {
    if (n >= mCounts.length) {
      build(Math.max(n, Math.max(8, 5 * (mCounts.length - 1) / 4)));
    }
    return mCounts[n][rank];
  }

  private Z atLeast(final int n, final int k) {
    if (k == 0) {
      return Functions.FACTORIAL.z(n);
    }
    if (n < mRank || k > n) {
      return Z.ZERO;
    }
    if (n >= mCounts.length) {
      build(Math.max(n, Math.max(8, 5 * (mCounts.length - 1) / 4)));
    }
    return mShortest ? mCounts[n][n + 1].subtract(mCounts[n][k]) : mCounts[n][k];
  }

  /**
   * Count permutations with the specified ranked length.
   * @param n permutation size
   * @param k cycle length
   * @return count
   */
  public Z count(final int n, final int k) {
    return atLeast(n, k).subtract(atLeast(n, k + 1));
  }

  /**
   * Sum the ranked length over all permutations.
   * @param size permutation size
   * @return total length
   */
  public Z total(final long size) {
    final int n = Math.toIntExact(size);
    Z sum = Z.ZERO;
    for (int k = 1; k <= (mShortest ? n - mRank + 1 : n / mRank); ++k) {
      sum = sum.add(atLeast(n, k));
    }
    return sum;
  }
}
