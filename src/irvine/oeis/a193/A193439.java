package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction1Sequence;

/**
 * A193439 exp( Sum_{n&gt;=1} a(n-1)*x^n/n!^3 ) = Sum_{n&gt;=0} a(n)/n!^3.
 * @author Gregory Morse
 */
public class A193439 extends MemoryFunction1Sequence<Z> {

  private int mN = -1;

  @Override
  protected Z compute(final int n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n - 1, k - 1).multiply(Binomial.binomial(n, k).square()).multiply(get(k - 1)).multiply(get(n - k)));
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(++mN);
  }
}
