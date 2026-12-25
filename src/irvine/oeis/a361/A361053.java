package irvine.oeis.a361;

import irvine.oeis.gf.ImplicitFactorialPowerSum;

/**
 * A361053 Expansion of e.g.f. A(x) satisfying A(x) = Sum_{n&gt;=0} (A(x)^n + 2)^n * x^n/n!.
 * @author Gregory Morse
 */
public class A361053 extends ImplicitFactorialPowerSum {

  /** Construct the sequence. */
  public A361053() {
    super(1, 2);
  }
}
