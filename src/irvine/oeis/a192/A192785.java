package irvine.oeis.a192;

import irvine.oeis.a190.A190822;

/**
 * A192785 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^n)*(1 + x^(2*n)*A(x)^2).
 * @author Gregory Morse
 */
public class A192785 extends A190822 {

  /** Construct the sequence. */
  public A192785() {
    super((k, s) -> RING.add(RING.one(), RING.shift(RING.multiply(RING.onePlusXToTheN(k), RING.square(s)), k)));
  }
}
