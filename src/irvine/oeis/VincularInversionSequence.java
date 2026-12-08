package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts inversion sequences avoiding the vincular patterns 10-0 or 2-01.
 * @author Gregory Morse
 */
public class VincularInversionSequence extends AbstractSequence {

  private final boolean mAdjacentFirst;
  private Z[][] mCounts = {{Z.ONE}};
  private int mN;
  private boolean mFirst = true;

  /**
   * Construct the series.
   * @param adjacentFirst true for 10-0, false for 2-01
   */
  protected VincularInversionSequence(final boolean adjacentFirst) {
    super(adjacentFirst ? 0 : 1);
    mAdjacentFirst = adjacentFirst;
    mN = adjacentFirst ? 0 : 1;
  }

  private Z firstPair() {
    // Row v-1 records v available values; the column is the number
    // of available values below the last entry. A descent makes
    // its new value unavailable subsequently, for a net change of
    // zero in v after the new upper bound of the next slot is added.
    final Z[][] next = new Z[mN + 1][];
    Z total = Z.ZERO;
    for (int v = 1; v <= next.length; ++v) {
      final Z[] row = new Z[v];
      final Z[] same = v <= mCounts.length ? mCounts[v - 1] : null;
      final Z[] less = v >= 2 ? mCounts[v - 2] : null;
      Z suffix = Z.ZERO;
      if (same != null) {
        for (final Z item : same) {
          suffix = suffix.add(item);
        }
      }
      Z prefix = Z.ZERO;
      for (int j = 0; j < v; ++j) {
        if (same != null) {
          suffix = suffix.subtract(same[j]);
        }
        if (less != null && j < less.length) {
          prefix = prefix.add(less[j]);
        }
        row[j] = suffix.add(less != null && j < less.length ? prefix : Z.ZERO);
        total = total.add(row[j]);
      }
      next[v - 1] = row;
    }
    mCounts = next;
    return total;
  }

  private Z lastPair() {
    // A non-maximum can be appended only if it does not make an
    // ascent. A new maximum (or a repetition of it) is always legal.
    final Z[][] next = new Z[mN][];
    Z prefix = Z.ZERO;
    Z total = Z.ZERO;
    for (int m = 0; m < next.length; ++m) {
      final Z[] row = new Z[m + 1];
      final Z[] old = m < mCounts.length ? mCounts[m] : null;
      Z suffix = Z.ZERO;
      if (old != null) {
        for (int j = m; j >= 0; --j) {
          suffix = suffix.add(old[j]);
          row[j] = suffix;
        }
      } else {
        for (int j = 0; j < m; ++j) {
          row[j] = Z.ZERO;
        }
      }
      prefix = prefix.add(suffix);
      row[m] = prefix;
      next[m] = row;
      for (final Z item : row) {
        total = total.add(item);
      }
    }
    mCounts = next;
    return total;
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    ++mN;
    return mAdjacentFirst ? firstPair() : lastPair();
  }
}
