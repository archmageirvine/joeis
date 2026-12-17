package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A383556 G.f. A(x) satisfies [x^n] A(x)^n = [x^n] -1/A(x)^(n+1) for n &gt; 1 with A(0) = 1, A'(0) = 1.
 * @author Gregory Morse
 */
public class A383556 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, n).add(power(n, -1L - n));
  }
}
