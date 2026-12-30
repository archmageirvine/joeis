package irvine.oeis.a192;

import irvine.oeis.a190.A190862;

/**
 * A192623 G.f. satisfies: A(x) = Product_{n&gt;=0} (1 + x^(n+1)*A(x)^(2*n))/(1 - x^(n+1)*A(x)^(2*n)).
 * @author Gregory Morse
 */
public class A192623 extends A190862 {

  /** Construct the sequence. */
  public A192623() {
    super((k, s) -> RING.pow(s, 2 * (k - 1)));
  }
}
