package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.FussCatalanTable;

/**
 * A086610 Triangle of coefficients, read by rows, where T(n,k) is the coefficient of x^n*y^k in f(x,y) that satisfies f(x,y) = 1/(1-x) - x^2/(1-x)^2 + xy*f(x,y)^2.
 * @author Sean A. Irvine
 */
public class A086610 extends FussCatalanTable {

  /** Construct the sequence. */
  public A086610() {
    super(2, Order.ROWS);
  }

  @Override
  protected Z basePower(final long n, final long k, final long r) {
    Z sum = Z.ZERO;
    for (long i = 0; i <= Math.min(r, n / 2); ++i) {
      sum = sum.signedAdd((i & 1) == 0, Binomial.binomial(r, i).multiply(Binomial.binomial(r + n - i - 1, n - 2 * i)));
    }
    return sum;
  }
}
