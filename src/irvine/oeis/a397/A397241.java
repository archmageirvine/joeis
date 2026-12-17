package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A397241 G.f. A(x) satisfies n * [x^n] A(x)^n = (n-1) * [x^n] A(x)^(n+1) for n &gt; 1.
 * @author Gregory Morse
 */
public class A397241 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, n + 1).multiply(n - 1).subtract(power(n, n).multiply(n));
  }
}
