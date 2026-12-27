package irvine.oeis.a301;

import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A301927 G.f. A(x) satisfies: x = Sum_{n&gt;=1} x^n / ( (1-x)^(n^2) * A(x)^n ).
 * @author Gregory Morse
 */
public class A301927 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A301927() {
    super((k, s) -> RING.add(RING.one(),
      RING.multiply(RING.pow(RING.oneMinusXToTheN(1), -(k + 1) * (k + 1)), RING.pow(s, -k))));
  }
}
