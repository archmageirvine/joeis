package irvine.oeis.a273;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A273264 Volume of unit n-ball, rounded to the nearest integer.
 * @author Gregory Morse
 */
public class A273264 extends Sequence1 {

  private long mN = 0;
  private CR mEven = CR.ONE;
  private CR mOdd = CR.TWO;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.TWO;
    }
    if ((mN & 1) == 0) {
      mEven = mEven.multiply(CR.TAU).divide(mN);
      return mEven.round();
    }
    mOdd = mOdd.multiply(CR.TAU).divide(mN);
    return mOdd.round();
  }
}
