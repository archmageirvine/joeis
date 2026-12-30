package irvine.oeis.a186;

import irvine.math.cr.CR;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A186577 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^[n*phi^2] where phi = (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A186577 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A186577() {
    super((k, s) -> RING.pow(s, CR.PHI.square().multiply(k).floor()));
  }
}
