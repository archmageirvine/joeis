package irvine.oeis.a192;

import irvine.oeis.a190.A190822;

/**
 * A192784 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^n*A(x)^(n^2)).
 * @author Gregory Morse
 */
public class A192784 extends A190822 {

  /** Construct the sequence. */
  public A192784() {
    super((k, s) -> RING.pow(s, k * k));
  }
}
