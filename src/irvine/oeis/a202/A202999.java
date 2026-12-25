package irvine.oeis.a202;

import irvine.oeis.gf.ImplicitFactorialPowerSum;

/**
 * A202999 Expansion of e.g.f. A(x) satisfying A(x) = Sum_{n&gt;=0} (A(x)^n + 1)^n * x^n/n!.
 * @author Gregory Morse
 */
public class A202999 extends ImplicitFactorialPowerSum {

  /** Construct the sequence. */
  public A202999() {
    super(1, 1);
  }
}
