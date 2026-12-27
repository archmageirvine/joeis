package irvine.oeis.a320;

import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A320951 G.f.: A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * (1+x)^(n*(n+1)) / A(x)^n.
 * @author Gregory Morse
 */
public class A320951 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A320951() {
    super((k, s) -> RING.multiply(RING.pow(RING.onePlusXToTheN(1), k * (k + 1)), RING.pow(s, -k)));
  }
}
