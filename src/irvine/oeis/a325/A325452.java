package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A325452 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n * A(x)^(n*(n+1)/2) = Sum_{n&gt;=0} x^n / [Product_{k=1..n} 1 - k*x].
 * @author Gregory Morse
 */
public class A325452 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    Z sum = Functions.BELL.z(n + 1);
    for (int k = 2; k <= n + 1; ++k) {
      sum = sum.subtract(power(n + 1 - k, k * (k + 1L) / 2));
    }
    return sum;
  }
}
