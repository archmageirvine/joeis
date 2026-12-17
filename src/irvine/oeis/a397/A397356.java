package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A397356 G.f. satisfies: [x^n] 1/A(x)^(n^2) = [x^n] 1/A(x)^(n^2-1) for n &gt; 1 with A(0) = A'(0) = 1.
 * @author Gregory Morse
 */
public class A397356 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, -(long) n * n).subtract(power(n, 1L - (long) n * n));
  }
}
