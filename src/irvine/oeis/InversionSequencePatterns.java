package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts inversion sequences excluding a pair of successive comparison relations.
 * @author Gregory Morse
 */
public class InversionSequencePatterns extends Sequence0 {

  /** Relations used on successive entries of an inversion sequence. */
  protected enum Relation {
    /** Less than. */
    LESS(1),
    /** Equal to. */
    EQUAL(2),
    /** Greater than. */
    GREATER(4),
    /** Less than or equal to. */
    LESS_EQUAL(3),
    /** Different from. */
    NOT_EQUAL(5);

    private final int mMask;

    Relation(final int mask) {
      mMask = mask;
    }
  }

  private final int mFirst;
  private final int mSecond;
  private Z[] mAll = {Z.ONE};
  private Z[] mMarked = {Z.ZERO};
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param first forbidden triple's comparison of its first two entries
   * @param second forbidden triple's comparison of its last two entries
   */
  protected InversionSequencePatterns(final Relation first, final Relation second) {
    mFirst = first.mMask;
    mSecond = second.mMask;
  }

  private static Z[] prefix(final Z[] values) {
    final Z[] sum = new Z[values.length + 1];
    sum[0] = Z.ZERO;
    for (int j = 0; j < values.length; ++j) {
      sum[j + 1] = sum[j].add(values[j]);
    }
    return sum;
  }

  private static Z sum(final Z[] prefix, final int value, final int mask) {
    final int last = prefix.length - 1;
    final int lo = Math.min(value, last);
    final int hi = Math.min(value + 1, last);
    Z result = (mask & 1) == 0 ? Z.ZERO : prefix[lo];
    if ((mask & 2) != 0) {
      result = result.add(prefix[hi].subtract(prefix[lo]));
    }
    if ((mask & 4) != 0) {
      result = result.add(prefix[last].subtract(prefix[hi]));
    }
    return result;
  }

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ONE;
    }
    final Z[] counts = prefix(mAll);
    final Z[] marked = prefix(mMarked);
    mAll = new Z[mN];
    mMarked = new Z[mN];
    Z result = Z.ZERO;
    for (int v = 0; v < mN; ++v) {
      // Discard extensions with both forbidden comparisons; remember
      // which remaining extensions have the first comparison at the end.
      mAll[v] = counts[counts.length - 1].subtract(sum(marked, v, mSecond));
      mMarked[v] = sum(counts, v, mFirst).subtract(sum(marked, v, mFirst & mSecond));
      result = result.add(mAll[v]);
    }
    return result;
  }
}
