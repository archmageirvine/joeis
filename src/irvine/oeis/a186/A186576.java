package irvine.oeis.a186;

import irvine.math.cr.CR;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A186576 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^[n*phi] where phi = (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A186576 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A186576() {
    super((k, s) -> RING.pow(s, CR.PHI.multiply(k).floor()));
  }
}
