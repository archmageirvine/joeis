package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialPowerSum;

/**
 * A385907 E.g.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (1/(1-x)^n - A(x))^n / n!.
 * @author Gregory Morse
 */
public class A385907 extends ImplicitExponentialPowerSum {

  /** Construct the sequence. */
  public A385907() {
    super(0, 1, j -> Z.ONE, false);
  }
}
