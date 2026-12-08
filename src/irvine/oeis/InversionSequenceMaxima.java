package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts inversion sequences whose earlier pairs impose lower bounds on new entries.
 * @author Gregory Morse
 */
public class InversionSequenceMaxima extends Sequence0 {

  /** Comparisons that a forbidden pair makes with a later entry. */
  protected enum Bounds {
    /** Both earlier values are at least the last value. */
    WEAK_WEAK(1, 1, false),
    /** The first is at least the last value, and the second is strictly greater. */
    WEAK_STRICT(1, 0, false),
    /** The first is strictly greater than the last value, and the second is at least it. */
    STRICT_WEAK(0, 1, false),
    /** Both earlier values are strictly greater than the last value. */
    STRICT_STRICT(0, 0, false),
    /** Two distinct earlier values are strictly greater than the last value. */
    DISTINCT(0, 0, true);

    private final int mFirst;
    private final int mSecond;
    private final boolean mDistinct;

    Bounds(final int first, final int second, final boolean distinct) {
      mFirst = first;
      mSecond = second;
      mDistinct = distinct;
    }
  }

  private final Bounds mBounds;
  private Z[][] mCounts = {{Z.ONE}};
  private Z[] mTotals = {Z.ONE};
  private int mN = -1;

  /**
   * Construct the series for the indicated forbidden comparisons.
   * @param bounds forbidden comparisons
   */
  protected InversionSequenceMaxima(final Bounds bounds) {
    mBounds = bounds;
  }

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ONE;
    }
    final int first = mBounds.mFirst;
    final int second = mBounds.mSecond;
    final Z[][] next = new Z[mN][];
    final Z[] totals = new Z[mN];
    Z result = Z.ZERO;
    // The state is (maximum, least permitted next value). Appending x
    // forbids future y below min(maximum + first, x + second).
    for (int max = 0; max < mN; ++max) {
      final Z[] row = new Z[max + first + 1];
      Arrays.fill(row, Z.ZERO);
      // When x is a new maximum, every state with the old maximum can
      // append it. They all give the same new lower bound.
      for (int old = 0; old < max; ++old) {
        row[old + first] = mTotals[old];
      }
      if (max < mCounts.length) {
        final Z[] old = mCounts[max];
        Z prefix = Z.ZERO;
        // A smaller x gives the lower bound x + second; its multiplicity
        // is the prefix sum over old lower bounds at most x.
        for (int x = 0; x < max; ++x) {
          prefix = prefix.add(old[x]);
          row[x + second] = row[x + second].add(prefix);
        }
        if (mBounds.mDistinct) {
          // Repeating the maximum creates no new restriction: every smaller
          // distinct value has already been paired with this maximum.
          for (int x = 0; x <= max; ++x) {
            row[x] = row[x].add(old[x]);
          }
        } else {
          final int bound = max + Math.min(first, second);
          row[bound] = row[bound].add(prefix).add(max < old.length ? old[max] : Z.ZERO);
        }
      }
      Z total = Z.ZERO;
      for (final Z count : row) {
        total = total.add(count);
      }
      next[max] = row;
      totals[max] = total;
      result = result.add(total);
    }
    mCounts = next;
    mTotals = totals;
    return result;
  }
}
