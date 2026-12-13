package irvine.oeis.a333;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.Sequence0;

/**
 * A333629 Least k such that the runs-resistance of the k-th composition in standard order is n.
 * @author Gregory Morse
 */
public class A333629 extends Sequence0 {
  private int mN = -1;

  private static final class Search {
    private final int mWidth;
    private Z mBest;

    private Search(final int width) {
      mWidth = width;
    }

    private boolean fits(final int weight, final int length, final int steps) {
      long sum = weight;
      long parts = length;
      // An inverse has 'sum' parts. At least floor(parts/2) run labels
      // must be greater than 1, by the disjoint adjacent pairs.
      for (int j = 0; j < steps; ++j) {
        final long next = sum + parts / 2;
        if (next > mWidth) {
          return false;
        }
        parts = sum;
        sum = next;
      }
      return true;
    }

    private void lastInverse(final int[] runs, final int length) {
      // An optimal label cannot exceed 3: one of 1, 2 and 3 differs
      // from both its neighbors and would lower the weight.
      final long[][] costs = new long[runs.length + 1][4];
      for (int j = runs.length - 1; j >= 0; --j) {
        for (int previous = 0; previous <= 3; ++previous) {
          long best = Long.MAX_VALUE;
          for (int label = 1; label <= 3; ++label) {
            if (label != previous) {
              best = Math.min(best, (long) label * runs[j] + costs[j + 1][label]);
            }
          }
          costs[j][previous] = best;
        }
      }
      if (costs[0][0] <= mWidth) {
        final int[] parts = new int[length];
        int previous = 0;
        int start = 0;
        for (int j = 0; j < runs.length; ++j) {
          int label = 3;
          // Among equal weights, the larger first differing part gives the smaller rank.
          while (label == previous || (long) label * runs[j] + costs[j + 1][label] != costs[j][previous]) {
            --label;
          }
          Arrays.fill(parts, start, start + runs[j], label);
          start += runs[j];
          previous = label;
        }
        final Z value = CompositionParts.rank(parts);
        if (mBest == null || value.compareTo(mBest) < 0) {
          mBest = value;
        }
      }
    }

    private void labels(final int[] runs, final int[] parts, final int index, final int start,
                        final int previous, final int excess, final int budget, final int steps) {
      if (index == runs.length) {
        inverse(parts, budget - excess, steps);
      } else {
        final int length = runs[index];
        for (int value = 1; value <= 1 + excess / length; ++value) {
          if (value != previous) {
            Arrays.fill(parts, start, start + length, value);
            labels(runs, parts, index + 1, start + length, value, excess - (value - 1) * length, budget, steps);
          }
        }
      }
    }

    private void inverse(final int[] runs, final int sum, final int steps) {
      if (!fits(sum, runs.length, steps)) {
        return;
      }
      if (steps == 1) {
        lastInverse(runs, sum);
      } else {
        // The inverse has sum parts; bound its weight by the remaining iterations.
        int lo = sum;
        int hi = mWidth;
        while (lo < hi) {
          final int mid = lo + (hi - lo + 1) / 2;
          if (fits(mid, sum, steps - 1)) {
            lo = mid;
          } else {
            hi = mid - 1;
          }
        }
        labels(runs, new int[sum], 0, 0, 0, lo - sum, lo, steps - 1);
      }
    }

    private Z find(final int steps) {
      for (int a = 2; a <= mWidth && fits(a, 1, steps); ++a) {
        inverse(new int[] {a}, a, steps);
      }
      return mBest;
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Taking alternating labels 1, 2 gives a non-singleton inverse
    // at each step from (2), so some finite width always succeeds.
    for (int width = 2; ; width = Math.incrementExact(width)) {
      final Z value = new Search(width).find(mN);
      if (value != null) {
        return value;
      }
    }
  }
}
