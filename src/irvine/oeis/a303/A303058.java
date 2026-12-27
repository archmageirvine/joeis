package irvine.oeis.a303;

import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A303058 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} (1+x)^(n^2) * x^n / A(x)^n.
 * @author Gregory Morse
 */
public class A303058 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A303058() {
    super((k, s) -> RING.multiply(RING.pow(RING.onePlusXToTheN(1), k * k), RING.pow(s, -k)));
  }
}
