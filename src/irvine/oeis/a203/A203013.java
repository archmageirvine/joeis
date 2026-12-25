package irvine.oeis.a203;

import irvine.oeis.gf.ImplicitFactorialPowerSum;

/**
 * A203013 Expansion of e.g.f. A(x) satisfying A(x) = Sum_{n&gt;=0} (2*A(x)^n - 1)^n * x^n/n!.
 * @author Gregory Morse
 */
public class A203013 extends ImplicitFactorialPowerSum {

  /** Construct the sequence. */
  public A203013() {
    super(2, -1);
  }
}
