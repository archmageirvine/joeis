package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.Sequence0;

/**
 * A219649
 * @author Gregory Morse
 */
public class A219649 extends Sequence0 {

  private Z mN = Z.NEG_ONE;
  private Z mCurrent = null;

  @Override
  public Z next() {
    if (mCurrent == null || mCurrent.isZero()) {
      mN = mN.add(1);
      mCurrent = mN;
    } else {
      mCurrent = mCurrent.subtract(Zeckendorf.encode(mCurrent).bitCount());
    }
    return mCurrent;
  }
}
