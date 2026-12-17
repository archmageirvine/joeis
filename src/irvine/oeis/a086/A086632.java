package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.FussCatalanTable;

/**
 * A086632 Triangle of coefficients, read by rows, where T(n,k) is the coefficient of x^n*y^k in f(x,y) that satisfies f(x,y) = 1/(1-x) - x^2/(1-x)^3 + xy*f(x,y)^3.
 * @author Sean A. Irvine
 */
public class A086632 extends FussCatalanTable {

  /** Construct the sequence. */
  public A086632() {
    super(3, Order.ROWS);
  }

  @Override
  protected Z basePower(final long n, final long k, final long r) {
    Z sum = Z.ZERO;
    for (long i = 0; i <= Math.min(r, n / 2); ++i) {
      sum = sum.signedAdd((i & 1) == 0, Binomial.binomial(r, i).multiply(Binomial.binomial(r + n - 1, n - 2 * i)));
    }
    return sum;
  }
}
