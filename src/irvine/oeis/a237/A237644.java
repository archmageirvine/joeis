package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A237644 G.f. satisfies: a(n) = [x^n] ( A(x)^n + 1/A(x)^n ) for n&gt;1, with a(0)=a(1)=1.
 * @author Gregory Morse
 */
public class A237644 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    return power(n, n).add(power(n, -n));
  }
}
