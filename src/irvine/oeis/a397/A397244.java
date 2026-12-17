package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A397244 G.f. A(x) satisfies (2*n) * [x^n] A(x)^(2*n) = (2*n-1) * [x^n] A(x)^(2*n+1) for n &gt; 1.
 * @author Gregory Morse
 */
public class A397244 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, 2L * n + 1).multiply(2L * n - 1).subtract(power(n, 2L * n).multiply(2L * n));
  }
}
