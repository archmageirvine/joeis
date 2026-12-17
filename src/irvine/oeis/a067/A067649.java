package irvine.oeis.a067;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A067649 Numerators of power series for sqrt(1+x^2)/sqrt(1-x).
 * @author Sean A. Irvine
 */
public class A067649 extends Sequence0 {

  private long mN = 0;
  private Q mA = Q.ZERO;
  private Q mB = Q.ZERO;
  private Q mC = Q.ONE;

  @Override
  public Z next() {
    // 2(1-x)(1+x^2) F'(x) = (1+2x-x^2) F(x).
    final Q next = mC.multiply(2 * mN + 1).add(mB.multiply(4 - 2 * mN)).add(mA.multiply(2 * mN - 5)).divide(2 * mN + 2);
    ++mN;
    mA = mB;
    mB = mC;
    mC = next;
    return mB.num();
  }
}
