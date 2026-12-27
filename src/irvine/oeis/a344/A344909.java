package irvine.oeis.a344;

import irvine.math.q.Q;
import irvine.oeis.triangle.RationalTriangle;

/**
 * A344909 T(n, k) = numerator([x^k] [z^n] ((1 - i*z)/(1 + i*z))^(i*x)*(1 + z^2)^(-3/4)). Numerators of the coefficients of the symmetric Meixner-Pollaczek polynomials P^(3/4)_{n}(x, Pi/2). Triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A344909 extends RationalTriangle {

  @Override
  protected Q compute(final int n, final int k) {
    if (n == 0) {
      return Q.ONE;
    }
    return get(n - 1, k - 1).multiply(4).subtract(get(n - 2, k).multiply(2L * n - 1)).divide(2L * n);
  }

  /** Construct the sequence. */
  public A344909() {
    super(0);
  }
}
