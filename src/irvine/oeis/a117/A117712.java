package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A117712 Number of pentagonal numbers with n digits.
 * @author Gregory Morse
 */
public class A117712 extends Sequence1 {

  private Z mPower = Z.ONE;
  private Z mCount = Z.ZERO;

  @Override
  public Z next() {
    mPower = mPower.multiply(10);
    final Z prev = mCount;
    // Include the one-digit pentagonal number zero.
    mCount = mPower.multiply(24).subtract(23).sqrt().add(1).divide(6).add(1);
    return mCount.subtract(prev);
  }
}
