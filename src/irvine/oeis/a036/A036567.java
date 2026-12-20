package irvine.oeis.a036;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A036567 Basic numbers used in Sedgewick-Incerpi upper bound for shell sort.
 * @author Sean A. Irvine
 */
public class A036567 extends Sequence0 {

  private static final Q C = new Q(5, 2);
  private int mN = -1;
  private Z mProduct = Z.ONE;

  @Override
  public Z next() {
    Z m = C.pow(++mN).ceiling();
    while (!mProduct.gcd(m).equals(Z.ONE)) {
      m = m.add(1);
    }
    mProduct = mProduct.multiply(m);
    return m;
  }
}
