package irvine.oeis;

import irvine.math.z.Z;

/**
 * Count compositions with distinct adjacent differences.
 * @author Gregory Morse
 */
public class DistinctCompositionDifferences extends AbstractSequence {

  /** Pairs used to form differences. */
  public enum Boundary {
    /** Consecutive parts. */
    LINEAR,
    /** Include a leading zero. */
    FROM_ZERO,
    /** Include the transition back to the first part. */
    CIRCULAR
  }

  private final Boundary mBoundary;
  private final boolean mAbsolute;
  private final boolean mNecklace;
  private int mN;
  private boolean[] mUsed;
  private int[] mParts;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param boundary pairs of parts to compare
   * @param absolute take absolute differences
   * @param necklace count only lexicographically least rotations
   */
  protected DistinctCompositionDifferences(final int offset, final Boundary boundary, final boolean absolute, final boolean necklace) {
    super(offset);
    mN = offset - 1;
    mBoundary = boundary;
    mAbsolute = absolute;
    mNecklace = necklace;
  }

  private int index(final int delta) {
    return mAbsolute ? Math.abs(delta) : mN + delta;
  }

  private long count(final int remaining, final int length, final int period) {
    if (remaining == 0) {
      if (mNecklace && length % period != 0) {
        return 0;
      }
      return mBoundary != Boundary.CIRCULAR || !mUsed[index(mParts[1] - mParts[length])] ? 1 : 0;
    }
    // A necklace prefix can repeat its current period or start a longer
    // period by increasing the next part, never by decreasing it.
    final int lower = mNecklace ? mParts[length + 1 - period] : 1;
    long total = 0;
    for (int part = lower; part <= remaining; ++part) {
      final int d = index(part - mParts[length]);
      if (!mUsed[d]) {
        mUsed[d] = true;
        mParts[length + 1] = part;
        total = Math.addExact(total, count(remaining - part, length + 1, part == lower ? period : length + 1));
        mUsed[d] = false;
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    mParts = new int[mN + 1];
    mUsed = new boolean[2 * mN + 1];
    Z sum = Z.ZERO;
    for (int first = 1; first <= mN; ++first) {
      mParts[1] = first;
      mUsed[index(first)] = mBoundary == Boundary.FROM_ZERO;
      sum = sum.add(count(mN - first, 1, 1));
      mUsed[index(first)] = false;
    }
    return sum;
  }
}
