package irvine.oeis.a004;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A004130 Numerators in expansion of (1-x)^{-1/4}.
 * @author Sean A. Irvine
 */
public class A004130 extends Sequence0 {

  private long mN = 0;
  private Q mA = Q.ONE;

  @Override
  public Z next() {
    final Z res = mA.num();
    mA = mA.multiply(4 * mN + 1).divide(4 * mN + 4);
    ++mN;
    return res;
  }
}
