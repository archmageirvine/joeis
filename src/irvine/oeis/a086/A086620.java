package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.FussCatalanTable;

/**
 * A086620 Symmetric square table of coefficients, read by antidiagonals, where T(n,k) is the coefficient of x^n*y^k in f(x,y) that satisfies f(x,y) = 1/(1-x-y) + xy*f(x,y)^2.
 * @author Sean A. Irvine
 */
public class A086620 extends FussCatalanTable {

  /** Construct the sequence. */
  public A086620() {
    super(2, Order.ANTIDIAGONALS);
  }

  @Override
  protected Z basePower(final long n, final long k, final long r) {
    return Binomial.binomial(r + n + k - 1, n + k).multiply(Binomial.binomial(n + k, k));
  }
}
