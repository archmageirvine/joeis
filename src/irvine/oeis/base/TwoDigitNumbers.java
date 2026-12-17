package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * Positive numbers written using only two specified nonzero digits.
 * @author Gregory Morse
 */
public class TwoDigitNumbers extends Sequence1 implements DirectSequence {

  private final int mBase;
  private final int mLow;
  private final int mHigh;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param base radix
   * @param low smaller digit
   * @param high larger digit
   */
  public TwoDigitNumbers(final int base, final int low, final int high) {
    if (low <= 0 || low >= high || high >= base) {
      throw new IllegalArgumentException();
    }
    mBase = base;
    mLow = low;
    mHigh = high;
  }

  @Override
  public Z a(final Z n) {
    // Drop the leading 1 of n + 1 to enumerate binary words in length-lexicographic order.
    final Z word = n.add(1);
    Z res = Z.ZERO;
    for (int k = word.bitLength() - 2; k >= 0; --k) {
      res = res.multiply(mBase).add(word.testBit(k) ? mHigh : mLow);
    }
    return res;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
