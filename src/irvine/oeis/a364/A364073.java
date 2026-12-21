package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A364073 Triangle read by rows: T(n, k) = Sum_{d=0..n-k} binomial(n, d)*StirlingS2(n-d, k)*624^(n-d-k), with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A364073 extends Triangle {

  /** Construct the sequence. */
  public A364073() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, k).multiply(624L * k + 1));
  }
}
