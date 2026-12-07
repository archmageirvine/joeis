package irvine.oeis.a087;

import irvine.math.polynomial.CyclotomicPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087653 Maximum difference between exponents in n-th cyclotomic polynomial.
 * @author Sean A. Irvine
 */
public class A087653 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Polynomial<Z> cp = CyclotomicPolynomials.cyclotomic(++mN);
    int max = 1;
    int nonzero = 0;
    for (int k = 1; k <= cp.degree(); ++k) {
      if (!cp.coeff(k).isZero()) {
        max = Math.max(max, k - nonzero);
        nonzero = k;
      }
    }
    return Z.valueOf(max);
  }
}

