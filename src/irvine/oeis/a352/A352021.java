package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A352021 G.f. A(x) satisfies: [x^n] A(x)^(2*n) = [x^n] ( A(x)^n + A(x)^(n+1) ), for n &gt; 1.
 * @author Gregory Morse
 */
public class A352021 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, 2L * n).subtract(power(n, n)).subtract(power(n, n + 1));
  }
}
