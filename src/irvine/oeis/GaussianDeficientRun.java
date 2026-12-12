package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a332.A332572;

/**
 * Find starts of consecutive runs of Gaussian norm-deficient integers.
 * @author Gregory Morse
 */
public class GaussianDeficientRun extends Sequence1 {

  private final A332572 mDeficient = new A332572();
  private final int mLength;
  private Z mPrevious = Z.NEG_ONE;
  private int mRun = 0;

  protected GaussianDeficientRun(final int length) {
    mLength = length;
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = mDeficient.next();
      mRun = n.subtract(1).equals(mPrevious) ? mRun + 1 : 1;
      mPrevious = n;
      if (mRun >= mLength) {
        return n.subtract(mLength - 1);
      }
    }
  }
}
