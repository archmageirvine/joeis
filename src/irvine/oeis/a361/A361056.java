package irvine.oeis.a361;

import irvine.oeis.gf.ImplicitFactorialPowerSum;

/**
 * A361056 Expansion of e.g.f. A(x) satisfying A(x) = Sum_{n&gt;=0} (2*A(x)^n + 1)^n * x^n/n!.
 * @author Gregory Morse
 */
public class A361056 extends ImplicitFactorialPowerSum {

  /** Construct the sequence. */
  public A361056() {
    super(2, 1);
  }
}
