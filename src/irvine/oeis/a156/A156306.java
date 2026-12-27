package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction1Sequence;

/**
 * A156306 E.g.f.: A(x) = exp( Sum_{n&gt;=1} sigma(n) * a(n-1)*x^n/n! ) = Sum_{n&gt;=0} a(n)*x^n/n! with a(0)=1.
 * @author Gregory Morse
 */
public class A156306 extends MemoryFunction1Sequence<Z> {

  private int mN = -1;

  @Override
  protected Z compute(final int n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n - 1, k - 1).multiply(Functions.SIGMA1.z(k)).multiply(get(k - 1)).multiply(get(n - k)));
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(++mN);
  }
}
