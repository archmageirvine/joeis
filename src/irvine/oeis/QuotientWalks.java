package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Count words with zero sum of consecutive Euclidean quotients.
 * @author Gregory Morse
 */
public final class QuotientWalks {

  private static final class Run {
    private final int mFirst;
    private final int mEnd;
    private final int mWeight;

    private Run(final int first, final int end, final int weight) {
      mFirst = first;
      mEnd = end;
      mWeight = weight;
    }
  }

  private final int mBound;
  private final List<List<Run>> mRuns = new ArrayList<>();
  private final List<Z> mCounts = new ArrayList<>();
  private Z[][] mBySum;

  /**
   * Construct the walk counter for the given bound.
   */
  public QuotientWalks(final int bound) {
    mBound = bound;
    final int size = 2 * bound + 1;
    mBySum = new Z[size][1];
    for (int k = 0; k < size; ++k) {
      final int b = k - bound;
      mBySum[k][0] = b == 0 ? Z.ZERO : Z.ONE;
      final List<Run> runs = new ArrayList<>();
      if (b != 0) {
        int first = 0;
        int weight = quotient(-bound, b);
        for (int j = 1; j < size; ++j) {
          final int q = quotient(j - bound, b);
          if (q != weight) {
            runs.add(new Run(first, j, weight));
            first = j;
            weight = q;
          }
        }
        runs.add(new Run(first, size, weight));
      }
      mRuns.add(runs);
    }
    mCounts.add(Z.valueOf(2L * bound));
  }

  private static int quotient(final int a, final int b) {
    return Math.floorDiv(a, Math.abs(b)) * Integer.signum(b);
  }

  private void advance() {
    final int size = mBySum.length;
    final int width = mBySum[0].length;
    final Z[][] prefix = new Z[size + 1][width];
    Arrays.fill(prefix[0], Z.ZERO);
    for (int a = 0; a < size; ++a) {
      for (int s = 0; s < width; ++s) {
        prefix[a + 1][s] = prefix[a][s].add(mBySum[a][s]);
      }
    }
    // Previous letters with the same quotient form an interval.
    final Z[][] next = new Z[size][width + 2 * mBound];
    final int zero = next[0].length / 2;
    Z total = Z.ZERO;
    for (int b = 0; b < size; ++b) {
      final Z[] counts = next[b];
      Arrays.fill(counts, Z.ZERO);
      for (final Run r : mRuns.get(b)) {
        final int shift = mBound + r.mWeight;
        for (int s = 0; s < width; ++s) {
          final Z count = r.mEnd == r.mFirst + 1 ? mBySum[r.mFirst][s] : prefix[r.mEnd][s].subtract(prefix[r.mFirst][s]);
          if (!count.isZero()) {
            counts[s + shift] = counts[s + shift].add(count);
          }
        }
      }
      total = total.add(counts[zero]);
    }
    mCounts.add(total);
    mBySum = next;
  }

  /**
   * Return the exact count.
   */
  public Z count(final long steps) {
    while (mCounts.size() <= steps) {
      advance();
    }
    return mCounts.get(Math.toIntExact(steps));
  }
}
