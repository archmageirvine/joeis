package irvine.oeis.base;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Total down steps following a specified rise in generalized Dyck paths.
 * @author Gregory Morse
 */
public class DyckPathDownSteps extends Sequence0 {

  private final int mRise;
  private final int mFloorDepth;
  private final int mIndex;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param rise height of each up step
   * @param depth permitted depth below the axis (less than the rise)
   * @param index one-based index of the marked up step
   */
  protected DyckPathDownSteps(final int rise, final int depth, final int index) {
    mRise = rise;
    mFloorDepth = depth;
    mIndex = index;
  }

  private Z count(final int h, final int k) {
    if (k == mIndex && mN == k) {
      return Z.valueOf(Math.max(0, h - mFloorDepth));
    }
    Z sum = Z.ZERO;
    for (int d = 0; d <= h; ++d) {
      if (k < mIndex) {
        sum = sum.add(count(h - d + mRise, k + 1));
      } else if (d > 0) {
        // Fix the following rise. Appending depth final falls gives a
        // bijection to paths ending on the lower boundary (Raney numbers).
        final int r = mN - k - 1;
        final long a = h - d + mRise + 1L;
        final long len = (mRise + 1L) * r + a;
        sum = sum.add(Binomial.binomial(len, r).multiply(a).divide(len).multiply(d));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return ++mN < mIndex ? Z.ZERO : count(mFloorDepth, 0);
  }
}
