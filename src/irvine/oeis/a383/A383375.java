package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A383375 G.f. A(x) satisfies [x^n] 1/A(x)^(n+1) = [x^n] 1/A(x)^(2*n+2) for n &gt; 1, with A'(0) = 1.
 * @author Gregory Morse
 */
public class A383375 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, -2L * n - 2).subtract(power(n, -1L - n)).divide(n + 1);
  }
}
