package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts bounded arrays with nondecreasing weighted row and column sums.
 * @author Gregory Morse
 */
public final class OrderedWeightedMargins {
  private static final long FREE = Long.MAX_VALUE;
  private final int mColumns;
  private final int mBound;
  private final int mRowPower;
  private final int mColumnPower;
  private int[][][] mGroups;
  private int[][] mLow;
  private int[][] mHigh;
  private final List<Z> mTotals = new ArrayList<>();
  private Z[][] mDense;
  private int mRadius;

  /**
   * Choose the fixed dimension and weights.
   * @param columns fixed number of columns
   * @param bound largest entry (entries start at zero)
   * @param rowPower exponent of the column index in the row sums
   * @param columnPower exponent of the row index in the column sums
   */
  public OrderedWeightedMargins(final int columns, final int bound, final int rowPower, final int columnPower) {
    mColumns = columns;
    mBound = bound;
    mRowPower = rowPower;
    mColumnPower = columnPower;
    mTotals.add(Z.ONE);
  }

  private void generate(final Map<Z, List<int[]>> groups, final Z[] weights, final int j,
                        final Z sum, final int[] entries) {
    if (j == entries.length) {
      final int[] diff = new int[j - 1];
      for (int k = 0; k < diff.length; ++k) {
        diff[k] = entries[k + 1] - entries[k];
      }
      groups.computeIfAbsent(sum, s -> new ArrayList<>()).add(diff);
    } else {
      for (int x = 0; x <= mBound; ++x) {
        entries[j] = x;
        generate(groups, weights, j + 1, sum.add(weights[j].multiply(x)), entries);
      }
    }
  }

  private void initialize() {
    if (mGroups == null) {
      final Z[] weights = new Z[mColumns];
      for (int j = 0; j < mColumns; ++j) {
        weights[j] = Z.valueOf(j + 1).pow(mRowPower);
      }
      final Map<Z, List<int[]>> groups = new TreeMap<>();
      generate(groups, weights, 0, Z.ZERO, new int[mColumns]);
      mGroups = groups.values().stream().map(rows -> rows.toArray(new int[0][])).toArray(int[][][]::new);
      mLow = new int[mGroups.length][mColumns - 1];
      mHigh = new int[mGroups.length][mColumns - 1];
      for (int s = 0; s < mGroups.length; ++s) {
        if (s > 0) {
          mLow[s] = mLow[s - 1].clone();
          mHigh[s] = mHigh[s - 1].clone();
        }
        for (final int[] r : mGroups[s]) {
          for (int j = 0; j < r.length; ++j) {
            mLow[s][j] = Math.min(mLow[s][j], r[j]);
            mHigh[s][j] = Math.max(mHigh[s][j], r[j]);
          }
        }
      }
      mDense = new Z[mGroups.length][];
      Arrays.fill(mDense, new Z[] {Z.ONE});
    }
  }

  private Z[][] unrestricted(final int rows) {
    final Z[][] ways = new Z[rows + 1][mGroups.length];
    Arrays.fill(ways[0], Z.ONE);
    for (int r = 1; r <= rows; ++r) {
      Z total = Z.ZERO;
      for (int s = 0; s < mGroups.length; ++s) {
        total = total.add(ways[r - 1][s].multiply(mGroups[s].length));
        ways[r][s] = total;
      }
    }
    return ways;
  }

  private void advanceDense(final int weight) {
    final int growth = mBound * weight;
    final int radius = mRadius + growth;
    final Z[][] next = new Z[mGroups.length][];
    for (int s = 0; s < mGroups.length; ++s) {
      final Z[] row = s == 0 ? new Z[2 * radius + 1] : next[s - 1].clone();
      for (final int[] d : mGroups[s]) {
        final int shift = growth + weight * d[0];
        for (int i = 0; i < mDense[s].length; ++i) {
          final Z z = mDense[s][i];
          if (z != null) {
            final int p = shift + i;
            row[p] = row[p] == null ? z : row[p].add(z);
          }
        }
      }
      next[s] = row;
    }
    Z total = Z.ZERO;
    final Z[] last = next[next.length - 1];
    for (int p = radius; p < last.length; ++p) {
      if (last[p] != null) {
        total = total.add(last[p]);
      }
    }
    mRadius = radius;
    mDense = next;
    mTotals.add(total);
  }

  private static final class Piece {
    private final long mLower;
    private final long mUpper;
    private final Z mCount;

    private Piece(final long lower, final long upper, final Z count) {
      mLower = lower;
      mUpper = upper;
      mCount = count;
    }
  }

  private final class Intervals {
    private final long[] mWeight;
    private final long[] mPrefix;
    private final Z[][] mWays;
    private final Map<Long, TreeMap<Long, Piece>> mCache = new HashMap<>();

    private Intervals(final long[] weight, final long[] prefix, final Z[][] ways) {
      mWeight = weight;
      mPrefix = prefix;
      mWays = ways;
    }

    private Piece count(final int n, final int s, final long delta) {
      if (n == 0) {
        return delta >= 0 ? new Piece(0, Long.MAX_VALUE, Z.ONE) : new Piece(Long.MIN_VALUE, -1, Z.ZERO);
      }
      final long minimum = -mLow[s][0] * mPrefix[n];
      if (delta >= minimum) {
        return new Piece(minimum, Long.MAX_VALUE, mWays[n][s]);
      }
      final long maximum = -mHigh[s][0] * mPrefix[n] - 1;
      if (delta <= maximum) {
        return new Piece(Long.MIN_VALUE, maximum, Z.ZERO);
      }
      final long key = (long) n * mGroups.length + s;
      final TreeMap<Long, Piece> parts = mCache.computeIfAbsent(key, k -> new TreeMap<>());
      final Map.Entry<Long, Piece> earlier = parts.floorEntry(delta);
      if (earlier != null && delta <= earlier.getValue().mUpper) {
        return earlier.getValue();
      }
      Z answer = Z.ZERO;
      long lower = Long.MIN_VALUE;
      long upper = Long.MAX_VALUE;
      if (mGroups[s].length == 1) {
        // A singleton score group forms one repeated suffix. Its length
        // can be selected in one step without choosing equal rows again.
        for (int k = 0; k <= n; ++k) {
          final long shift = (mPrefix[n] - mPrefix[n - k]) * mGroups[s][0][0];
          final Piece p = count(n - k, s - 1, delta + shift);
          answer = answer.add(p.mCount);
          lower = Math.max(lower, p.mLower == Long.MIN_VALUE ? p.mLower : p.mLower - shift);
          upper = Math.min(upper, p.mUpper == Long.MAX_VALUE ? p.mUpper : p.mUpper - shift);
        }
      } else {
        for (int i = 0; i <= s; ++i) {
          for (final int[] d : mGroups[i]) {
            final long shift = mWeight[n] * d[0];
            final Piece p = count(n - 1, i, delta + shift);
            answer = answer.add(p.mCount);
            lower = Math.max(lower, p.mLower == Long.MIN_VALUE ? p.mLower : p.mLower - shift);
            upper = Math.min(upper, p.mUpper == Long.MAX_VALUE ? p.mUpper : p.mUpper - shift);
          }
        }
      }
      final Piece result = new Piece(lower, upper, answer);
      parts.put(lower, result);
      return result;
    }
  }

  private static final class Delta {
    private final long[] mValues;
    private final int mHash;

    private Delta(final long[] values) {
      mValues = values;
      mHash = Arrays.hashCode(values);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object other) {
      return other instanceof Delta && Arrays.equals(mValues, ((Delta) other).mValues);
    }
  }

  private final class Multi {
    private final long[] mWeight;
    private final long[] mPrefix;
    private final Z[][] mWays;
    private final Map<Long, Map<Delta, Z>> mCache = new HashMap<>();

    private Multi(final long[] weight, final long[] prefix, final Z[][] ways) {
      mWeight = weight;
      mPrefix = prefix;
      mWays = ways;
    }

    private Z count(final int n, final int s, final long[] delta) {
      boolean settled = true;
      for (int j = 0; j < delta.length; ++j) {
        if (delta[j] != FREE) {
          if (delta[j] + mHigh[s][j] * mPrefix[n] < 0) {
            return Z.ZERO;
          }
          if (delta[j] + mLow[s][j] * mPrefix[n] >= 0) {
            delta[j] = FREE;
          } else {
            settled = false;
          }
        }
      }
      if (settled) {
        return mWays[n][s];
      }
      final Delta key = new Delta(delta);
      final Map<Delta, Z> parts = mCache.computeIfAbsent((long) n * mGroups.length + s, k -> new HashMap<>());
      final Z hit = parts.get(key);
      if (hit != null) {
        return hit;
      }
      Z answer = Z.ZERO;
      for (int i = 0; i <= s; ++i) {
        for (final int[] d : mGroups[i]) {
          final long[] copy = delta.clone();
          for (int j = 0; j < copy.length; ++j) {
            if (copy[j] != FREE) {
              copy[j] += d[j] * mWeight[n];
            }
          }
          answer = answer.add(count(n - 1, i, copy));
        }
      }
      parts.put(key, answer);
      return answer;
    }
  }

  private Z wide(final int n, final int s, final Z[] delta, final Z[] weight, final Z[] prefix, final Z[][] ways) {
    boolean settled = true;
    for (int j = 0; j < delta.length; ++j) {
      if (delta[j].add(prefix[n].multiply(mHigh[s][j])).signum() < 0) {
        return Z.ZERO;
      }
      settled &= delta[j].add(prefix[n].multiply(mLow[s][j])).signum() >= 0;
    }
    if (settled) {
      return ways[n][s];
    }
    Z answer = Z.ZERO;
    for (int i = 0; i <= s; ++i) {
      for (final int[] d : mGroups[i]) {
        final Z[] next = new Z[delta.length];
        for (int j = 0; j < delta.length; ++j) {
          next[j] = delta[j].add(weight[n].multiply(d[j]));
        }
        answer = answer.add(wide(n - 1, i, next, weight, prefix, ways));
      }
    }
    return answer;
  }

  /**
   * Get the count for a given row count minus one.
   * @param n number of rows minus one
   * @return the number of ordered arrays
   */
  public Z term(final long n) {
    final int rows = Math.toIntExact(n + 1);
    if (mColumns == 1) {
      return Functions.BINOMIAL.z((long) rows + mBound, mBound);
    }
    if (rows < mColumns) {
      return new OrderedWeightedMargins(rows, mBound, mColumnPower, mRowPower).term(mColumns - 1);
    }
    initialize();
    if (mColumns == 2 && mColumnPower <= 2 && mDense != null) {
      while (mTotals.size() <= rows && mDense != null) {
        final long w = Z.valueOf(mTotals.size()).pow(mColumnPower).longValueExact();
        final long cells = (2 * (mRadius + mBound * w) + 1) * mGroups.length;
        if (cells <= 1000000) {
          advanceDense((int) w);
        } else {
          mDense = null;
        }
      }
      if (mTotals.size() > rows) {
        return mTotals.get(rows);
      }
    }
    final Z[] weight = new Z[rows + 1];
    final Z[] prefix = new Z[rows + 1];
    prefix[0] = Z.ZERO;
    for (int i = 1; i <= rows; ++i) {
      weight[i] = Z.valueOf(i).pow(mColumnPower);
      prefix[i] = prefix[i - 1].add(weight[i]);
    }
    final Z[][] ways = unrestricted(rows);
    final int last = mGroups.length - 1;
    if (prefix[rows].multiply(4L * Math.max(1, mBound)).bitLength() > 63) {
      final Z[] delta = new Z[mColumns - 1];
      Arrays.fill(delta, Z.ZERO);
      return wide(rows, last, delta, weight, prefix, ways);
    }
    final long[] w = new long[rows + 1];
    final long[] p = new long[rows + 1];
    for (int i = 1; i <= rows; ++i) {
      w[i] = weight[i].longValue();
      p[i] = prefix[i].longValue();
    }
    return mColumns == 2 ? new Intervals(w, p, ways).count(rows, last, 0).mCount
      : new Multi(w, p, ways).count(rows, last, new long[mColumns - 1]);
  }
}
