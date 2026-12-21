package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A403504 Nonnegative integers reachable from 0 by steps u -&gt; v with v &gt; u and v^2 - u^2 a positive cube.
 * @author Sean A. Irvine
 */
public class A403504 extends Sequence1 {

  private final LongDynamicBooleanArray mA = new LongDynamicBooleanArray();
  private long mN = -1;

  @Override
  public Z next() {
    if (mN == -1) {
      mN = 0;
      mA.set(0);
      return Z.ZERO;
    }
    while (true) {
      final Z n2 = Z.valueOf(++mN).square();
      long x = 0;
      while (true) {
        final Z x3 = Z.valueOf(++x).pow(3);
        final Z w2 = n2.subtract(x3);
        if (w2.signum() < 0) {
          break;
        }
        final Z[] w = w2.sqrtAndRemainder();
        if (w[1].isZero() && mA.isSet(w[0].longValueExact())) {
          mA.set(mN);
          return Z.valueOf(mN);
        }
      }
    }
  }
}
