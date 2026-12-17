package irvine.oeis.a086;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.FussCatalanTable;

/**
 * A086629 Symmetric square table of coefficients, read by antidiagonals, where T(n,k) is the coefficient of x^n*y^k in f(x,y) that satisfies f(x,y) = 1/((1-x)*(1-y)) + x*y*f(x,y)^3.
 * @author Sean A. Irvine
 */
public class A086629 extends FussCatalanTable {

  protected A086629(final Order order) {
    super(3, order);
  }

  /** Construct the sequence. */
  public A086629() {
    this(Order.ANTIDIAGONALS);
  }

  @Override
  protected Z basePower(final long n, final long k, final long r) {
    return Binomial.binomial(r + n - 1, n).multiply(Binomial.binomial(r + k - 1, k));
  }
}
