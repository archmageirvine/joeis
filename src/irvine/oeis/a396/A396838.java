package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A396838 G.f. A(x) satisfies (n+1)^2 * a(n) = n*(n+2)/2 * [x^n] A(x)^2 for n &gt; 1.
 * @author Gregory Morse
 */
public class A396838 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, 2).multiply(n).multiply(n + 2).divide2();
  }
}
