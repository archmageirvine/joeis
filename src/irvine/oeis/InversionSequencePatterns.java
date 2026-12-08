package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts inversion sequences subject to restrictions on successive comparisons.
 * @author Gregory Morse
 */
public class InversionSequencePatterns extends Sequence0 {

  /** Relations used on successive entries of an inversion sequence. */
  protected enum Relation {
    /** No possible comparison. */
    NONE(0),
    /** Less than. */
    LESS(1),
    /** Equal to. */
    EQUAL(2),
    /** Greater than. */
    GREATER(4),
    /** Less than or equal to. */
    LESS_EQUAL(3),
    /** Different from. */
    NOT_EQUAL(5),
    /** Greater than or equal to. */
    GREATER_EQUAL(6),
    /** Any comparison. */
    ANY(7);

    private final int mMask;

    Relation(final int mask) {
      mMask = mask;
    }
  }

  private static final int COMPARISONS = 3;
  private final int[] mAllowed = new int[COMPARISONS];
  private Z[][] mLast;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param first forbidden triple's comparison of its first two entries
   * @param second forbidden triple's comparison of its last two entries
   */
  protected InversionSequencePatterns(final Relation first, final Relation second) {
    for (int c = 0; c < COMPARISONS; ++c) {
      mAllowed[c] = (second.mMask & (1 << c)) == 0 ? Relation.ANY.mMask : Relation.ANY.mMask ^ first.mMask;
    }
  }

  /**
   * Specify the permissible successors of the three possible preceding comparisons.
   * @param less what may follow a strict increase
   * @param equal what may follow equality
   * @param greater what may follow a strict decrease
   */
  protected InversionSequencePatterns(final Relation less, final Relation equal, final Relation greater) {
    final Relation[] cases = {less, equal, greater};
    for (int c = 0; c < COMPARISONS; ++c) {
      for (int p = 0; p < COMPARISONS; ++p) {
        if ((cases[p].mMask & (1 << c)) != 0) {
          mAllowed[c] |= 1 << p;
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ONE;
    }
    if (mN == 2) {
      mLast = new Z[][] {{Z.ZERO, Z.ONE}, {Z.ONE, Z.ZERO}, {Z.ZERO, Z.ZERO}};
      return Z.TWO;
    }
    final Z[][] next = new Z[COMPARISONS][mN];
    Z result = Z.ZERO;
    for (int c = 0; c < COMPARISONS; ++c) {
      final Z[] sums = new Z[mN];
      sums[0] = Z.ZERO;
      for (int v = 0; v < mN - 1; ++v) {
        Z total = sums[v];
        for (int p = 0; p < COMPARISONS; ++p) {
          if ((mAllowed[c] & (1 << p)) != 0) {
            total = total.add(mLast[p][v]);
          }
        }
        sums[v + 1] = total;
      }
      for (int v = 0; v < mN; ++v) {
        final Z value;
        if (c == 0) {
          value = sums[v];
        } else if (v == mN - 1) {
          value = Z.ZERO;
        } else if (c == 1) {
          value = sums[v + 1].subtract(sums[v]);
        } else {
          value = sums[mN - 1].subtract(sums[v + 1]);
        }
        next[c][v] = value;
        result = result.add(value);
      }
    }
    mLast = next;
    return result;
  }
}
