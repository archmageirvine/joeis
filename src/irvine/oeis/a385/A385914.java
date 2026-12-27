package irvine.oeis.a385;

import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A385914 G.f. A(x) satisfies 1 = Sum_{n&gt;=0} x^n * (1 + x*A(x)^(n+1))^n / A(x)^(n+1).
 * @author Gregory Morse
 */
public class A385914 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A385914() {
    super((k, s) -> RING.multiply(RING.pow(RING.add(RING.one(), RING.shift(RING.pow(s, k + 1), 1)), k), RING.pow(s, -k)));
  }
}
