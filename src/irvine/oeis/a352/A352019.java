package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A352019 G.f. A(x) satisfies: [x^n] A(x)^(n-1) = [x^n] -1/A(x)^n, for n &gt; 1.
 * @author Gregory Morse
 */
public class A352019 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, n - 1).add(power(n, -n));
  }
}
