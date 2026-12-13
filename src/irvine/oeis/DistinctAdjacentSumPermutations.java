package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import irvine.math.z.Z;

/**
 * Permutations of floor(p*i/q), 0 &lt;= i &lt; n, with all adjacent sums distinct.
 * @author Gregory Morse
 */
public class DistinctAdjacentSumPermutations extends Sequence1 {

  private final int mNumerator;
  private final int mDenominator;
  private int mN;

  /**
   * Construct the permutation counter.
   * @param numerator numerator of the scaling factor
   * @param denominator denominator of the scaling factor
   */
  protected DistinctAdjacentSumPermutations(final int numerator, final int denominator) {
    if (denominator < 1 || numerator < denominator) {
      throw new IllegalArgumentException("Expected a scaling factor of at least one");
    }
    mNumerator = numerator;
    mDenominator = denominator;
  }

  private static final class PathForest {
    private final int[][] mColors;
    private final int[][] mLower;
    private final int[][] mUpper;
    private final int mSplit;
    private final int mMask;
    private final int[] mMate;
    private final long[][] mOrders;
    private final int mN;

    private PathForest(final long[] values) {
      mN = values.length;
      mMate = new int[mN];
      final Map<Long, List<Integer>> colors = new TreeMap<>();
      for (int i = 0; i < mN; ++i) {
        mMate[i] = i;
        for (int j = i + 1; j < mN; ++j) {
          colors.computeIfAbsent(values[i] + values[j], k -> new ArrayList<>()).add(i | (j << 5));
        }
      }
      mColors = colors.values().stream().filter(g -> g.size() > 1)
        .sorted(Comparator.comparingInt(List::size))
        .map(g -> g.stream().mapToInt(e -> e).toArray()).toArray(int[][]::new);
      mSplit = (mN + 1) / 2;
      mMask = (1 << mSplit) - 1;
      mLower = new int[mColors.length][];
      mUpper = new int[mColors.length][];
      for (int c = 0; c < mColors.length; ++c) {
        final int[] blocked = new int[mN];
        final int[] group = mColors[c];
        for (int j = 0; j < group.length; ++j) {
          blocked[group[j] & 31] |= 1 << j;
          blocked[group[j] >>> 5] |= 1 << j;
        }
        final int all = (1 << group.length) - 1;
        mLower[c] = availability(blocked, 0, mSplit, all);
        mUpper[c] = availability(blocked, mSplit, mN - mSplit, all);
      }
      final long[] factorial = new long[mN + 1];
      factorial[0] = 1;
      for (int k = 1; k <= mN; ++k) {
        factorial[k] = k * factorial[k - 1];
      }
      mOrders = new long[mN][mN];
      for (int e = 0; e < mN; ++e) {
        for (int c = 0; c <= Math.min(e, mN - e); ++c) {
          mOrders[e][c] = factorial[mN - e] << c;
        }
      }
    }

    private static int[] availability(final int[] blocked, final int offset, final int length, final int all) {
      final int[] masks = new int[1 << length];
      masks[0] = all;
      for (int s = 1; s < masks.length; ++s) {
        masks[s] = masks[s & (s - 1)] & ~blocked[offset + Integer.numberOfTrailingZeros(s)];
      }
      return masks;
    }

    private int available(final int color, final int interior) {
      // Intersect two small tables instead of scanning the color's edges.
      return mLower[color][interior & mMask] & mUpper[color][interior >>> mSplit];
    }

    private long colors(final int start, final int edges, final int paths, final long weight, final int seen, final int interior) {
      // Contract each path into a block, with two orientations per nontrivial block.
      long count = weight * mOrders[edges][paths];
      if (edges + 2 < mN) {
        for (int k = start; k < mColors.length; ++k) {
          final int active = available(k, interior);
          if ((active & (active - 1)) != 0) {
            count += choose(k, active, 0, edges, paths, weight, seen, interior);
          }
        }
      }
      return count;
    }

    private long choose(final int color, final int active, final int picks, final int edges, final int paths,
                        final long weight, final int seen, final int interior) {
      long count = 0;
      if (picks >= 2) {
        // For t occurrences of a sum, sum_q binomial(t,q) (-1)^q (1-q)
        // is the indicator of t <= 1.
        final long w = (picks & 1) == 0 ? 1 - picks : picks - 1;
        count = colors(color + 1, edges, paths, weight * w, seen, interior);
      }
      final int[] group = mColors[color];
      if (edges + 1 < mN) {
        for (int left = active; left != 0 && (picks != 0 || (left & (left - 1)) != 0); left &= left - 1) {
          final int k = Integer.numberOfTrailingZeros(left);
          final int u = group[k] & 31;
          final int v = group[k] >>> 5;
          final int ends = 1 << u | 1 << v;
          // Only disjoint paths can occur in a permutation. On adding an edge,
          // join the two paths by updating their other endpoints, then undo.
          if (mMate[u] != v) {
            final int a = mMate[u];
            final int b = mMate[v];
            mMate[a] = b;
            mMate[b] = a;
            final int inner = interior | (seen & ends);
            count += choose(color, (left & (left - 1)) & available(color, inner), picks + 1,
              edges + 1, paths + 1 - Integer.bitCount(ends & seen), weight, seen | ends, inner);
            mMate[a] = u;
            mMate[b] = v;
          }
        }
      }
      return count;
    }
  }

  private Z search(final long[] values, final boolean[] used, final Set<Long> sums,
                   final int depth, final long first, final long previous) {
    if (depth == values.length) {
      // Count only the orientation in which the first endpoint is smaller.
      return first < previous ? Z.ONE : Z.ZERO;
    }
    Z total = Z.ZERO;
    for (int i = 0; i < values.length; ++i) {
      if (!used[i]) {
        final long next = values[i];
        final long sum = previous + next;
        if (depth == 0 || sums.add(sum)) {
          used[i] = true;
          total = total.add(search(values, used, sums, depth + 1, depth == 0 ? next : first, next));
          used[i] = false;
          if (depth > 0) {
            sums.remove(sum);
          }
        }
      }
    }
    return total;
  }

  @Override
  public Z next() {
    final long[] values = new long[++mN];
    for (int k = 0; k < mN; ++k) {
      values[k] = (long) k * mNumerator / mDenominator;
    }
    if (mN <= 20) {
      // Java long arithmetic gives the inclusion-exclusion sum modulo 2^64.
      // Its nonnegative result is <= 20!, so it is recovered exactly.
      return Z.valueOf(new PathForest(values).colors(0, 0, 0, 1, 0, 0));
    }
    return search(values, new boolean[mN], new HashSet<>(), 0, 0, 0).multiply2();
  }
}
