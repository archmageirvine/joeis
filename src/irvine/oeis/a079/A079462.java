package irvine.oeis.a079;

import irvine.math.z.Z;

/**
 * A079462 Nonzero coefficients of the polynomials in the numerator of the generating function x/(1-x-x^2) for the Fibonacci sequence and its successive derivatives starting with the constant.
 * @author Sean A. Irvine
 */
public class A079462 extends A079461 {

  @Override
  public Z next() {
    Z t;
    do {
      t = super.next();
    } while (t.isZero());
    return t;
  }
}
