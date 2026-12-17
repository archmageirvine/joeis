package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.FussCatalanTable;

/**
 * A086614 Triangle read by rows, where T(n,k) is the coefficient of x^n*y^k in f(x,y) that satisfies f(x,y) = 1/(1-x)^2 + xy*f(x,y)^2.
 * @author Sean A. Irvine
 */
public class A086614 extends FussCatalanTable {

  /** Construct the sequence. */
  public A086614() {
    super(2, Order.ROWS);
  }

  @Override
  protected Z basePower(final long n, final long k, final long r) {
    return Binomial.binomial(2 * r + n - 1, n);
  }
}
