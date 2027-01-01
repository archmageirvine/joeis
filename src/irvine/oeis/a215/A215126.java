package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A215126 E.g.f.: Sum_{n&gt;=0} D^(n*(n-1)/2) (x + x^2)^(n*(n+1)/2) / (n*(n+1)/2)!, where operator D^n = d^n/dx^n.
 * @author Gregory Morse
 */
public class A215126 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      final long p = (long) k * (k + 1) / 2;
      final int j = n - k;
      if (j <= p) {
        sum = sum.add(Functions.BINOMIAL.z(p + j, j).multiply(Functions.BINOMIAL.z(p, j)).multiply(Functions.FACTORIAL.z(j)));
      }
    }
    return sum;
  }
}
