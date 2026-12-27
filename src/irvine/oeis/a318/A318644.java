package irvine.oeis.a318;

import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A318644 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} (1+x)^(n*(n+1)/2) * x^n / A(x)^n.
 * @author Gregory Morse
 */
public class A318644 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A318644() {
    super((k, s) -> RING.multiply(RING.pow(RING.onePlusXToTheN(1), k * (k + 1) / 2), RING.pow(s, -k)));
  }
}
