package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A352020 G.f. A(x) satisfies: [x^n] A(x)^(2*n+1) = [x^n] 2*A(x)^(n+1), for n &gt; 1.
 * @author Gregory Morse
 */
public class A352020 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, 2L * n + 1).subtract(power(n, n + 1).multiply2());
  }
}
