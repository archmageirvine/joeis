package irvine.oeis.a059;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008288;

/**
 * A059484 Triangle T(n,k) = coefficient of x^n*y^k in 1/(1-x*y-x*y^2-x^2*y^3), read by rows in order 00, 10, 01, 20, 11, 02, ...
 * @author Sean A. Irvine
 */
public class A059484 extends Sequence0 {

  private final A008288 mDelannoy = new A008288();
  private long mN = -1;
  private long mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    // Substitute u = x*y and v = x*y^2 in 1/(1-u-v-u*v).
    final long u = 2 * (mN - mM) - mM;
    final long v = mM - (mN - mM);
    return u < 0 || v < 0 ? Z.ZERO : mDelannoy.get(u, v);
  }
}
