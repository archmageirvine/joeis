package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialPowerSum;

/**
 * A326095 E.g.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (exp(n*x) - A(x))^n / n!.
 * @author Gregory Morse
 */
public class A326095 extends ImplicitExponentialPowerSum {

  /** Construct the sequence. */
  public A326095() {
    super(0, 0, j -> Z.ONE, false);
  }
}
