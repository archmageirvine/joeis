package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialPowerSum;

/**
 * A353740 E.g.f. A(x) satisfies: 1 = Sum_{n&gt;=0} 3^n * (exp(n*x) - A(x))^n / n!.
 * @author Gregory Morse
 */
public class A353740 extends ImplicitExponentialPowerSum {

  /** Construct the sequence. */
  public A353740() {
    super(0, 0, j -> Z.THREE.pow(j - 1), false);
  }
}
