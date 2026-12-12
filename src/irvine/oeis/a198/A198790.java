package irvine.oeis.a198;

import irvine.math.Josephus;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A198790
 * @author Gregory Morse
 */
public class A198790 extends Sequence1 {

  private int mN = 0;
  private Z mK = Z.ZERO;
  private Z mPeriod = Z.ZERO;

  @Override
  public Z next() {
    mK = mK.add(1);
    if (mK.compareTo(mPeriod) > 0) {
      mPeriod = mN == 0 ? Z.ONE : Functions.LCM.z(mPeriod, Z.valueOf(mN + 1));
      ++mN;
      mK = Z.ONE;
    }
    return Z.valueOf(Josephus.survivor(mN, mK));
  }
}
