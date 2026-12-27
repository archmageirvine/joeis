package irvine.oeis.a385;

import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A385913 G.f. satisfies 1 = Sum_{n&gt;=0} x^n * (1 + x*A(x)^n)^n / A(x)^(n+1).
 * @author Gregory Morse
 */
public class A385913 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A385913() {
    super((k, s) -> RING.multiply(RING.pow(RING.add(RING.one(), RING.shift(RING.pow(s, k), 1)), k), RING.pow(s, -k)));
  }
}
