package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A345362 Fixed points of A345352.
 * @author Gregory Morse
 */
public class A345362 extends Sequence1 {

  private int mHalf = 1;
  private Z mLow = Z.ZERO;
  private Z mHigh = Z.ONE;

  private void advance() {
    mHalf *= 2;
    mHigh = Z.ONE;
    mLow = Z.ZERO;
  }

  // Each half of the padded word must independently be palindromic.
  private Z palindrome(final Z prefix) {
    Z v = prefix;
    for (int i = 0; i < mHalf / 2; ++i) {
      v = v.multiply2().add(prefix.testBit(i) ? 1 : 0);
    }
    return v;
  }

  @Override
  public Z next() {
    if (mHalf == 1) {
      final Z t = mLow;
      mLow = mLow.add(1);
      if (mLow.equals(Z.FOUR)) {
        advance();
      }
      return t;
    }
    final Z t = palindrome(mHigh).shiftLeft(mHalf).add(palindrome(mLow));
    mLow = mLow.add(1);
    if (mLow.bitLength() > mHalf / 2) {
      mLow = Z.ZERO;
      mHigh = mHigh.add(1);
      if (mHigh.bitLength() > mHalf / 2) {
        advance();
      }
    }
    return t;
  }
}
