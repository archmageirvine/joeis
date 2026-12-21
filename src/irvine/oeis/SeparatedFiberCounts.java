package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts endofunctions by the multiplicities and separation of their nonempty fiber sizes.
 * @author Gregory Morse
 */
public final class SeparatedFiberCounts {
  private final int mGap;
  private Z[] mCounts = {};

  /**
   * Create a counter for one gap and multiplicity bound.
   * @param gap minimum difference between distinct sizes and maximum allowed multiplicity
   */
  public SeparatedFiberCounts(final int gap) {
    mGap = gap;
  }

  private static Z[][] binomial(final int limit) {
    final Z[][] choose = new Z[limit + 1][];
    for (int s = 0; s <= limit; ++s) {
      choose[s] = new Z[s + 1];
      choose[s][0] = Z.ONE;
      choose[s][s] = Z.ONE;
      for (int j = 1; j < s; ++j) {
        choose[s][j] = choose[s - 1][j - 1].add(choose[s - 1][j]);
      }
    }
    return choose;
  }

  private Z[][] empty(final int limit) {
    final Z[][] table = new Z[limit + 1][];
    int blocks = 0;
    for (int s = 0; s <= limit; ++s) {
      final int next = blocks + 1;
      final long q = next / mGap;
      final long r = next % mGap;
      // Fill the smallest allowable size mGap times before proceeding.
      final long minimum = next + mGap * (mGap * q * (q - 1) / 2 + r * q);
      if (minimum <= s) {
        ++blocks;
      }
      table[s] = new Z[blocks + 1];
    }
    table[0][0] = Z.ONE;
    return table;
  }

  private Z[] compute(final int limit) {
    final Z[][] choose = binomial(limit);
    final Z[][] empty = empty(limit);
    final Z[][][] history = new Z[Math.min(mGap, limit + 1)][][];
    Z[][] current = empty;
    for (int size = 1; size <= limit; ++size) {
      final Z[][] source = mGap == 1 ? current : size <= mGap ? empty : history[size % history.length];
      final Z[][] next;
      if (mGap == 1) {
        next = current;
      } else {
        next = new Z[current.length][];
        for (int s = 0; s < current.length; ++s) {
          next[s] = current[s].clone();
        }
      }
      for (int s = limit; s >= size; --s) {
        Z multiplicityFactor = choose[s][size];
        final Z[] target = next[s];
        for (int j = 1, rem = s - size; j <= mGap && rem >= 0; ++j, rem -= size) {
          final Z[] from = source[rem];
          for (int blocks = rem == 0 ? 0 : 1; blocks < from.length; ++blocks) {
            if (from[blocks] != null) {
              final int total = blocks + j;
              final Z addition = multiplicityFactor.multiply(from[blocks]);
              target[total] = target[total] == null ? addition : target[total].add(addition);
            }
          }
          if (j < mGap && rem >= size) {
            multiplicityFactor = multiplicityFactor.multiply(choose[rem][size]).divide(j + 1);
          }
        }
      }
      history[size % history.length] = next;
      current = next;
    }
    final Z[] totals = new Z[limit + 1];
    totals[0] = Z.ONE;
    for (int n = 1; n <= limit; ++n) {
      Z total = Z.ZERO;
      Z falling = Z.ONE;
      for (int b = 1; b < current[n].length; ++b) {
        falling = falling.multiply(n - b + 1);
        if (current[n][b] != null) {
          total = total.add(falling.multiply(current[n][b]));
        }
      }
      totals[n] = total;
    }
    return totals;
  }

  /**
   * Count endofunctions on n labels.
   * @param n number of labels
   * @return the number satisfying the fiber size conditions
   */
  public Z a(final long n) {
    if (mGap == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    final int size = Math.toIntExact(n);
    if (size >= mCounts.length) {
      mCounts = compute(Math.max(size, Math.max(12, (mCounts.length * 3 / 2) - 1)));
    }
    return mCounts[size];
  }
}
