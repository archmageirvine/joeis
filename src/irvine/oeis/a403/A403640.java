package irvine.oeis.a403;

import irvine.math.polynomial.CyclotomicPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403640 allocated for Iurii Kirpichev.
 * @author Sean A. Irvine
 */
public class A403640 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Polynomial<Z> cp = CyclotomicPolynomials.cyclotomic(++mN);
    Z lcm = Z.ONE;
    for (long k = 1; k <= cp.degree(); ++k) {
      if (!cp.coeff(k).isZero()) {
        lcm = lcm.lcm(k + 1);
      }
    }
    return lcm;
  }
}
