package irvine.oeis.a341;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A341287 Triangle read by rows: T(n,k) = Sum_{i=0..n-1} binomial(n-1, i)*T(n-1-i,k-1) - Sum_{i=1..n-1} binomial(n-1,i)*T(n-1-i,k) for 1 &lt;= k &lt;= n+1 with T(0,1) = 1 (and T(n,k) = 0 otherwise).
 * @author Gregory Morse
 */
public class A341287 extends Triangle {

  @Override
  public Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int i = 0; i < n; ++i) {
      final int r = n - 1 - i;
      final Z binomial = Binomial.binomial(n - 1, i);
      if (k > 0 && k - 1 <= r) {
        total = total.add(binomial.multiply(get(r, k - 1)));
      }
      if (i > 0 && k <= r) {
        total = total.subtract(binomial.multiply(get(r, k)));
      }
    }
    return total;
  }
}
