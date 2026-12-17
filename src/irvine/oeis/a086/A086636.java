package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.FussCatalanTable;

/**
 * A086636 Triangle of coefficients, read by rows, where T(n,k) is the coefficient of x^n*y^k in f(x,y) that satisfies f(x,y) = (3-sqrt(1-4x))/2 + xy*f(x,y)^3.
 * @author Sean A. Irvine
 */
public class A086636 extends FussCatalanTable {

  /** Construct the sequence. */
  public A086636() {
    super(3, Order.ROWS);
  }

  @Override
  protected Z basePower(final long n, final long k, final long r) {
    // B = 1 + x C(x), with C the Catalan generating function.
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (long i = 1; i <= Math.min(r, n); ++i) {
      sum = sum.add(Binomial.binomial(r, i).multiply(Binomial.binomial(2 * n - i, n)).multiply(i).divide(2 * n - i));
    }
    return sum;
  }
}
