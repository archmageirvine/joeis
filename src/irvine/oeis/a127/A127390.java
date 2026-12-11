package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.HighlyCompositeNumbers;

/**
 * A127390 Sum of all n-digit highly composite numbers.
 * @author Gregory Morse
 */
public class A127390 extends Sequence1 {
  private final HighlyCompositeNumbers mNumbers = new HighlyCompositeNumbers();
  private Z mHead = mNumbers.next();
  private Z mBound = Z.ONE;

  @Override
  public Z next() {
    mBound = mBound.multiply(10);
    Z total = Z.ZERO;
    while (mHead.compareTo(mBound) < 0) {
      total = total.add(mHead);
      mHead = mNumbers.next();
    }
    return total;
  }
}
