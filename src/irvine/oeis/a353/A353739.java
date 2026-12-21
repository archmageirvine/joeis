package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialPowerSum;

/**
 * A353739 E.g.f. A(x) satisfies: 1 = Sum_{n&gt;=0} 2^n * (exp(n*x) - A(x))^n / n!.
 * @author Gregory Morse
 */
public class A353739 extends ImplicitExponentialPowerSum {

  /** Construct the sequence. */
  public A353739() {
    super(0, 0, j -> Z.ONE.shiftLeft(j - 1), false);
  }
}
