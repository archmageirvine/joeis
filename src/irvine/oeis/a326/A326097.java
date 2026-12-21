package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialPowerSum;

/**
 * A326097 E.g.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ((1+x)^n - A(x))^n / n!.
 * @author Gregory Morse
 */
public class A326097 extends ImplicitExponentialPowerSum {

  /** Construct the sequence. */
  public A326097() {
    super(0, -1, j -> Z.ONE, false);
  }
}
