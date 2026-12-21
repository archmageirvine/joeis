package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialPowerSum;

/**
 * A326014 E.g.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (exp(n*x) - A(x))^n * x^n/n!.
 * @author Gregory Morse
 */
public class A326014 extends ImplicitExponentialPowerSum {

  /** Construct the sequence. */
  public A326014() {
    super(0, 0, j -> Z.ONE, true);
  }
}
