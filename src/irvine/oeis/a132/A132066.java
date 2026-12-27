package irvine.oeis.a132;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A132066 Irregular array: the sum of the first m terms of row n is the m-th positive divisor of n.
 * @author Gregory Morse
 */
public class A132066 extends Sequence1 {

  private long mN = 0;
  private Z[] mD = {};
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mD.length) {
      mD = Jaguar.factor(++mN).divisorsSorted();
      mK = 0;
    }
    final Z prev = mK == 0 ? Z.ZERO : mD[mK - 1];
    return mD[mK++].subtract(prev);
  }
}
