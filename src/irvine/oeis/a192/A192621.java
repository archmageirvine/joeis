package irvine.oeis.a192;

import irvine.oeis.a190.A190862;

/**
 * A192621 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^n*A(x)^2)/(1 - x^n*A(x)^2).
 * @author Gregory Morse
 */
public class A192621 extends A190862 {

  /** Construct the sequence. */
  public A192621() {
    super((k, s) -> RING.square(s));
  }
}
