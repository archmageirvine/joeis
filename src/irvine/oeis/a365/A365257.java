package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A365257 The five digits of a(n) and their four successive absolute first differences are all distinct.
 * @author Gregory Morse
 */
public class A365257 extends Sequence1 {

  private final int[] mDigits;
  private final int mLimit;
  private int mN;

  protected A365257(final int width) {
    mDigits = new int[width];
    mLimit = width == 5 ? 100000 : 10000;
    mN = mLimit / 10 - 1;
  }

  /** Construct the sequence. */
  public A365257() {
    this(5);
  }

  private boolean is(final int n) {
    int t = n;
    int seen = 0;
    for (int k = 0; k < mDigits.length; ++k) {
      mDigits[k] = t % 10;
      seen |= 1 << mDigits[k];
      t /= 10;
    }
    // In both sequences the rows of the difference triangle total nine digits.
    int remaining = 9 - mDigits.length;
    for (int len = mDigits.length - 1; remaining > 0; --len) {
      remaining -= len;
      for (int k = 0; k < len; ++k) {
        mDigits[k] = Math.abs(mDigits[k] - mDigits[k + 1]);
        seen |= 1 << mDigits[k];
      }
    }
    return Integer.bitCount(seen) == 9;
  }

  @Override
  public Z next() {
    while (mN < mLimit - 1) {
      if (is(++mN)) {
        return Z.valueOf(mN);
      }
    }
    return null;
  }
}
