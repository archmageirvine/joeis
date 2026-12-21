package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a007.A007405;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A325453 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n * A(x)^(n^2) = Sum_{n&gt;=0} x^n / [Product_{k=1..n} 1 - (2*k-1)*x].
 * @author Gregory Morse
 */
public class A325453 extends ImplicitPowerSeries {

  private final Sequence mDowling = new A007405().skip(2);

  @Override
  protected Z solve(final int n) {
    Z sum = mDowling.next();
    for (int k = 2; k <= n + 1; ++k) {
      sum = sum.subtract(power(n + 1 - k, (long) k * k));
    }
    return sum;
  }
}
