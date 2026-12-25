package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A298668 Number T(n,k) of set partitions of [n] into k blocks such that the absolute difference between least elements of consecutive blocks is always &gt; 1; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=ceiling(n/2), read by rows.
 * @author Gregory Morse
 */
public class A298668 extends Sequence0 {

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > (mN + 1) / 2) {
      ++mN;
      mK = 0;
    }
    if (mK == 0) {
      return mN == 0 ? Z.ONE : Z.ZERO;
    }
    return Functions.FACTORIAL.z(mK - 1).multiply(Functions.STIRLING2.z(mN - mK + 1, mK));
  }
}
