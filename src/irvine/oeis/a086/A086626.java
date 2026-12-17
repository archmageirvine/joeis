package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.FussCatalanTable;

/**
 * A086626 Symmetric square table of coefficients, read by antidiagonals, where T(n,k) is the coefficient of x^n*y^k in f(x,y) that satisfies f(x,y) = (1-x*y)/((1-x)*(1-y)) + x*y*f(x,y)^3.
 * @author Sean A. Irvine
 */
public class A086626 extends FussCatalanTable {

  protected A086626(final Order order) {
    super(3, order);
  }

  /** Construct the sequence. */
  public A086626() {
    this(Order.ANTIDIAGONALS);
  }

  @Override
  protected Z basePower(final long n, final long k, final long r) {
    Z sum = Z.ZERO;
    for (long i = 0; i <= Math.min(r, Math.min(n, k)); ++i) {
      sum = sum.signedAdd((i & 1) == 0, Binomial.binomial(r, i).multiply(Binomial.binomial(r + n - i - 1, n - i)
        .multiply(Binomial.binomial(r + k - i - 1, k - i))));
    }
    return sum;
  }
}
