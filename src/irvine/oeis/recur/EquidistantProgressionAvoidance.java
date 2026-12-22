package irvine.oeis.recur;

import java.util.Arrays;
import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Greedy sequence avoiding arithmetic progressions at equally spaced indices.
 * @author Gregory Morse
 */
public class EquidistantProgressionAvoidance extends AbstractSequence {
  /** Order in which an arithmetic progression is forbidden. */
  protected enum Order {
    ORDERED, RISING, FALLING, ANY_ORDER, SYMMETRIC
  }

  private final int mMinimum;
  private final int mLength;
  private final Order mOrder;
  private final boolean mIncreasing;
  private final BitSet mForbidden = new BitSet();
  private long[] mTerms = new long[16];
  private int mN = 0;

  /**
   * Construct the greedy sequence.
   * @param offset first sequence index
   * @param minimum smallest term allowed at the first index
   * @param length length of the forbidden progression
   * @param order order in which the progression is tested
   * @param increasing whether terms must strictly increase
   */
  protected EquidistantProgressionAvoidance(final int offset, final int minimum, final int length,
                                            final Order order, final boolean increasing) {
    super(offset);
    if (length != 3 && length != 4 || length == 4 && (order == Order.ANY_ORDER || order == Order.SYMMETRIC)) {
      throw new IllegalArgumentException("Expected 3- or 4-term ordered progressions, or 3-term unordered progressions");
    }
    mMinimum = minimum;
    mLength = length;
    mOrder = order;
    mIncreasing = increasing;
  }

  private void mark(final long v, final long start, final long limit) {
    final long j = v - start;
    if (j >= 0 && j < limit) {
      mForbidden.set(Math.toIntExact(j));
    }
  }

  @Override
  public Z next() {
    final long start = mIncreasing && mN > 0 ? mTerms[mN - 1] + 1 : mMinimum;
    mForbidden.clear();
    if (mOrder == Order.SYMMETRIC && mN > 0) {
      // By reflection the new right endpoint can be used. The triple with
      // both new endpoints has midpoint at zero.
      mark(mTerms[0], start, mN);
      for (int d = 1; d < mN; ++d) {
        mark(2 * mTerms[mN - d] - mTerms[Math.abs(mN - d - d)], start, mN);
      }
    } else {
      final int steps = mN / (mLength - 1);
      final long limit = (mOrder == Order.ANY_ORDER ? 3L : 1L) * steps;
      for (int d = 1; d <= steps; ++d) {
        final long x = mTerms[mN - (mLength - 1) * d];
        final long y = mTerms[mN - (mLength - 2) * d];
        if (mOrder == Order.RISING && x > y || mOrder == Order.FALLING && x < y) {
          continue;
        }
        final long z = 2 * y - x;
        if (mLength == 4) {
          if (mTerms[mN - d] == z) {
            mark(2 * z - y, start, limit);
          }
        } else {
          mark(z, start, limit);
          if (mOrder == Order.ANY_ORDER) {
            mark(2 * x - y, start, limit);
            if (((x + y) & 1) == 0) {
              mark((x + y) / 2, start, limit);
            }
          }
        }
      }
    }
    // At most limit distinct values can be forbidden, so only the first
    // limit candidates need marking.
    final long term = start + mForbidden.nextClearBit(0);
    if (mN == mTerms.length) {
      mTerms = Arrays.copyOf(mTerms, Math.multiplyExact(mTerms.length, 2));
    }
    mTerms[mN++] = term;
    return Z.valueOf(term);
  }
}
