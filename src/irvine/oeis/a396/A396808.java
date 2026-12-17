package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A396808 G.f. A(x) satisfies (n+1) * [x^n] A(x)^(n+1) = n * [x^n] A(x)^(n+2) for n &gt; 1.
 * @author Gregory Morse
 */
public class A396808 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, n + 2).multiply(n).subtract(power(n, n + 1).multiply(n + 1));
  }
}
