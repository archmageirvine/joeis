package irvine.oeis.a361;

import irvine.oeis.gf.ImplicitFactorialPowerSum;

/**
 * A361055 Expansion of e.g.f. A(x) satisfying A(x) = Sum_{n&gt;=0} (A(x)^n + 4)^n * x^n/n!.
 * @author Gregory Morse
 */
public class A361055 extends ImplicitFactorialPowerSum {

  /** Construct the sequence. */
  public A361055() {
    super(1, 4);
  }
}
