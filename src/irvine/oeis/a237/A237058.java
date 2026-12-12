package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003309;

/**
 * A237058 Inverse permutation to A237056.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A237058 extends Sequence1 {

  private final Sequence mLudic = new A003309();
  private Z mNextLudic = mLudic.next();
  private Z mCount = Z.ZERO;
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mNextLudic.compareTo(mN) < 0) {
      mNextLudic = mLudic.next();
    }
    if (mN.equals(mNextLudic)) {
      mCount = mCount.add(1);
      return mCount.multiply2().subtract(1);
    }
    return mN.subtract(mCount).multiply2();
  }
}
