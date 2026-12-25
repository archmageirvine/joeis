package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001597;

/**
 * A340640 Perfect powers such that the two immediately adjacent perfect powers have at least one largest exponent A025479 greater than 2.
 * @author Gregory Morse
 */
public class A340640 extends Sequence1 {

  private final A001597 mPowers = new A001597();
  private Z mCurrent = mPowers.next();
  private Z mNext = mPowers.next();

  private static boolean higherPower(final Z n) {
    return n.isPower() != null && n.auxiliary() > 2;
  }

  @Override
  public Z next() {
    while (true) {
      final Z prev = mCurrent;
      mCurrent = mNext;
      mNext = mPowers.next();
      if (higherPower(prev) || higherPower(mNext)) {
        return mCurrent;
      }
    }
  }
}
