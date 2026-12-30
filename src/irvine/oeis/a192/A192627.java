package irvine.oeis.a192;

import irvine.oeis.a190.A190862;

/**
 * A192627 G.f. satisfies: A(x) = Product_{n&gt;=0} (1 + x*(x+x^2)^n)/(1 - x*(x+x^2)^n).
 * @author Gregory Morse
 */
public class A192627 extends A190862 {

  /** Construct the sequence. */
  public A192627() {
    super((k, s) -> RING.pow(RING.onePlusXToTheN(1), k - 1));
  }
}
