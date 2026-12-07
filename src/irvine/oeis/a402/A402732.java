package irvine.oeis.a402;

import irvine.math.polynomial.CyclotomicPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402732 Least common multiple of the positive exponents occurring in the n-th cyclotomic polynomial.
 * @author Sean A. Irvine
 */
public class A402732 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Polynomial<Z> cp = CyclotomicPolynomials.cyclotomic(++mN);
    Z lcm = Z.ONE;
    for (int k = 2; k <= cp.degree(); ++k) {
      if (!cp.coeff(k).isZero()) {
        lcm = lcm.lcm(k);
      }
    }
    return lcm;
  }
}

