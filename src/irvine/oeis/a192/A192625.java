package irvine.oeis.a192;

import irvine.oeis.a190.A190822;

/**
 * A192625 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^n*A(x))^2/((1-x^n)*(1 - x^n*A(x)^2)).
 * @author Gregory Morse
 */
public class A192625 extends A190822 {

  /** Construct the sequence. */
  public A192625() {
    super((k, s) -> RING.divide(RING.square(RING.add(RING.one(), s)), RING.multiply(RING.oneMinusXToTheN(k), RING.subtract(RING.one(), RING.shift(RING.square(s), k)))));
  }
}
