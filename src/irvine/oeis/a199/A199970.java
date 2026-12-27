package irvine.oeis.a199;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A199970 a(n) = the smallest number m with the smallest non-divisor n such that 1&lt;n&lt;m, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A199970 extends Sequence1 {

  private Z mLcm = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    final long n = ++mN;
    Z result = Z.ZERO;
    if (mLcm.mod(n) != 0) {
      result = mLcm.multiply(Z.valueOf(n).divide(mLcm).add(1));
      if (result.mod(n) == 0) {
        result = result.add(mLcm);
      }
    }
    mLcm = mLcm.lcm(Z.valueOf(n));
    return result;
  }
}
