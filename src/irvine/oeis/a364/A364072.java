package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A364072 Triangle read by rows: T(n, k) = Sum_{d=0..n-k} binomial(n, d)*StirlingS2(n-d, k)*63^(n-d-k), with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A364072 extends Triangle {

  /** Construct the sequence. */
  public A364072() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, k).multiply(63L * k + 1));
  }
}
