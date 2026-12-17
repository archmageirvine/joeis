package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087791 Indices n such that S^n(1) is an integer where S(x) = 3/2*ceiling(x).
 * @author Sean A. Irvine
 */
public class A087791 extends Sequence1 {

  private static final Q T = new Q(3, 2);
  private Q mA = null;
  private long mN = 0;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Q.ONE;
      return Z.ZERO;
    }
    while (true) {
      ++mN;
      mA = T.multiply(mA.ceiling());
      if (mA.isInteger()) {
        return Z.valueOf(mN);
      }
    }
  }
}

