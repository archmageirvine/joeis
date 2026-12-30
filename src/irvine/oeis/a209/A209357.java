package irvine.oeis.a209;

import irvine.oeis.a190.A190822;

/**
 * A209357 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^(n+1)*A(x)) / (1 - x^n).
 * @author Gregory Morse
 */
public class A209357 extends A190822 {

  /** Construct the sequence. */
  public A209357() {
    super((k, s) -> RING.divide(RING.add(RING.one(), RING.shift(s, 1)), RING.oneMinusXToTheN(k)));
  }
}
