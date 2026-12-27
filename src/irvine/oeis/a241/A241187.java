package irvine.oeis.a241;

import irvine.math.z.Z;

/**
 * A241187 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) = denominator of Integral_{x=0..n} binomial(x,k).
 * @author Gregory Morse
 */
public class A241187 extends A241186 {

  @Override
  protected Z compute(final int n, final int k) {
    return integral(n, k).den();
  }
}
