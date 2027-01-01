package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Count representations by 4^k (1 + ax^2 + y^2) + bz^2 with 0 &lt;= x &lt;= y.
 * @author Gregory Morse
 */
public class ScaledSquareSumSequence extends Sequence1 {

  private final int mA;
  private final int mB;
  private int mN = 0;
  private long[] mCounts = new long[1];

  /**
   * Construct the sequence.
   * @param a positive coefficient of x squared
   * @param b positive coefficient of z squared
   */
  protected ScaledSquareSumSequence(final int a, final int b) {
    mA = a;
    mB = b;
  }

  /** Additional coordinate restriction. */
  protected boolean accept(final long x, final long y, final long z) {
    return true;
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = new long[Math.multiplyExact(2, mN)];
      for (long scale = 1; scale < mCounts.length; scale *= 4) {
        final long limit = (mCounts.length - 1) / scale - 1;
        for (long y = 0; y * y <= limit; ++y) {
          for (long x = 0; x <= y && mA * x * x + y * y <= limit; ++x) {
            final long base = scale * (1 + mA * x * x + y * y);
            for (long z = 0; base + mB * z * z < mCounts.length; ++z) {
              final long n = base + mB * z * z;
              if (n >= mN && accept(x, y, z)) {
                ++mCounts[(int) n];
              }
            }
          }
        }
      }
    }
    return Z.valueOf(mCounts[mN]);
  }
}
