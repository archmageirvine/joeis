package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A399032 Triangle read by rows: T(n,m) = (binomial(n-1,m)/(n - 1))*Sum_{k=0..m} binomial(3*(n-m-1),n-m-k-2)*binomial(m,k)*2^(m-k), with 0 &lt;= k &lt;= n - 2.
 * @author Gregory Morse
 */
public class A399032 extends Triangle {

  /** Construct the sequence. */
  public A399032() {
    setOffset(2);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int i = 0; i <= Math.min(k, n - k); ++i) {
      sum = sum.add(Functions.BINOMIAL.z(3L * (n + 1 - k), n - k - i).multiply(Functions.BINOMIAL.z(k, i)).shiftLeft(k - i));
    }
    return sum.multiply(Functions.BINOMIAL.z(n + 1, k)).divide(n + 1);
  }
}
