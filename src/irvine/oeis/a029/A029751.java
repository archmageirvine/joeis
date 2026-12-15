package irvine.oeis.a029;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A029751 Eight times the signed sum of fifth powers of the divisors d of n, with a positive sign when n/d is odd and a negative sign when n/d is even; a(0) = 1.
 * @author Sean A. Irvine
 */
public class A029751 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(mN).divisors()) {
      sum = sum.signedAdd(((mN / dd.longValueExact()) & 1) == 0, dd.pow(5));
    }
    return sum.abs().multiply(8);
  }
}
