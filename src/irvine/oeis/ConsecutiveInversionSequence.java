package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts inversion sequences avoiding one consecutive pattern of length three.
 * These patterns are counted by the last-entry recurrences in
 * <a href="https://dmtcs.episciences.org/5856">Auli and Elizalde</a>.
 * @author Gregory Morse
 */
public class ConsecutiveInversionSequence extends Sequence0 {

  /** Forbidden consecutive patterns. */
  protected enum Pattern {
    /** A strict descent followed by a new maximum of the triple. */
    P102,
    /** The last value is strictly between the preceding values, in descending order. */
    P201,
    /** The two equal outside values are smaller than the middle one. */
    P010,
    /** The two equal outside values are larger than the middle one. */
    P101
  }

  private final Pattern mPattern;
  private Z[] mOlder = {};
  private Z[] mPrevious = {Z.ONE};
  private Z mTotal = Z.ONE;
  private int mN = -1;

  /**
   * Construct the series for the indicated pattern.
   * @param pattern pattern to avoid
   */
  protected ConsecutiveInversionSequence(final Pattern pattern) {
    mPattern = pattern;
  }

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ONE;
    }
    final Z[] byLast = new Z[mN];
    Z total = Z.ZERO;
    Z sum = Z.ZERO;
    if (mPattern == Pattern.P201) {
      for (final Z count : mOlder) {
        sum = sum.add(count);
      }
    }
    // The penultimate value can be freely appended to a two-shorter
    // avoider whenever it participates in one of these forbidden endings.
    // Count those endings and subtract them from all allowed prefixes.
    for (int v = 0; v < mN; ++v) {
      final Z count = v < mOlder.length ? mOlder[v] : Z.ZERO;
      final Z removed;
      switch (mPattern) {
        case P010:
          removed = v < mOlder.length ? count.multiply(mN - 2L - v) : Z.ZERO;
          break;
        case P101:
          removed = count.multiply(v);
          break;
        case P102:
          removed = sum;
          sum = sum.add(count.multiply(v));
          break;
        default: // P201: first value > last value > middle value.
          sum = sum.subtract(count);
          removed = sum.multiply(v);
          break;
      }
      byLast[v] = mTotal.subtract(removed);
      total = total.add(byLast[v]);
    }
    mOlder = mPrevious;
    mPrevious = byLast;
    mTotal = total;
    return total;
  }
}
