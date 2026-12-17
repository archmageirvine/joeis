package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A237652 G.f. satisfies: [x^n] A(x)^(n^2) = [x^n] A(x)^(n^2-1) for n&gt;1 with A(0)=A'(0)=1.
 * @author Gregory Morse
 */
public class A237652 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, (long) n * n - 1).subtract(power(n, (long) n * n));
  }
}
