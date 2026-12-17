package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.FussCatalanTable;

/**
 * A086612 Triangle of coefficients, read by rows, where T(n,k) is the coefficient of x^n*y^k in f(x,y) that satisfies f(x,y) = (1+x) - x^2*(1+x)^2 + x*y*f(x,y)^2.
 * @author Sean A. Irvine
 */
public class A086612 extends FussCatalanTable {

  /** Construct the sequence. */
  public A086612() {
    super(2, Order.ROWS);
  }

  @Override
  protected Z basePower(final long n, final long k, final long r) {
    Z sum = Z.ZERO;
    for (long i = 0; i <= Math.min(r, n / 2); ++i) {
      sum = sum.signedAdd((i & 1) == 0, Binomial.binomial(r, i).multiply(Binomial.binomial(r + i, n - 2 * i)));
    }
    return sum;
  }
}
