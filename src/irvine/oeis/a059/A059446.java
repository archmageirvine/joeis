package irvine.oeis.a059;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008288;

/**
 * A059446 Triangle T(n,k) = coefficient of x^n*y^k/(n!*k!) in 1/(1-x-y-x*y), read by rows in order 00, 10, 01, 20, 11, 02, ...
 * @author Sean A. Irvine
 */
public class A059446 extends Sequence0 {

  private final A008288 mDelannoy = new A008288();
  private long mN = -1;
  private long mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return mDelannoy.next().multiply(Functions.FACTORIAL.z(mN - mM)).multiply(Functions.FACTORIAL.z(mM));
  }
}
