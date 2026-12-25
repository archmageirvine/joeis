package irvine.oeis.a361;

import irvine.oeis.gf.ImplicitFactorialPowerSum;

/**
 * A361057 Expansion of e.g.f. A(x) satisfying A(x) = Sum_{n&gt;=0} (3*A(x)^n + 1)^n * x^n/n!.
 * @author Gregory Morse
 */
public class A361057 extends ImplicitFactorialPowerSum {

  /** Construct the sequence. */
  public A361057() {
    super(3, 1);
  }
}
