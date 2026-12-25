package irvine.oeis.a361;

import irvine.oeis.gf.ImplicitFactorialPowerSum;

/**
 * A361054 Expansion of e.g.f. A(x) satisfying A(x) = Sum_{n&gt;=0} (A(x)^n + 3)^n * x^n/n!.
 * @author Gregory Morse
 */
public class A361054 extends ImplicitFactorialPowerSum {

  /** Construct the sequence. */
  public A361054() {
    super(1, 3);
  }
}
