package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007088;

/**
 * A357774 Binary expansions of odd numbers with two zeros in their binary expansion.
 * @author Gregory Morse
 */
public class A357774 extends Sequence1 {

  private final A007088 mBinary = new A007088();
  private int mWidth = 4;
  private int mHigh = 2;
  private int mLow = 1;

  @Override
  public Z next() {
    final Z n = Z.ONE.shiftLeft(mWidth).subtract(1).subtract(Z.ONE.shiftLeft(mHigh)).subtract(Z.ONE.shiftLeft(mLow));
    if (--mLow == 0) {
      if (--mHigh == 1) {
        mHigh = ++mWidth - 2;
      }
      mLow = mHigh - 1;
    }
    return mBinary.a(n);
  }
}
