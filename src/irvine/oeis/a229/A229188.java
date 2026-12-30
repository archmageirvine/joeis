package irvine.oeis.a229;

import irvine.oeis.a178.A178087;

/**
 * A229188 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=1..n} (A(x) - x^k).
 * @author Gregory Morse
 */
public class A229188 extends A178087 {

  /** Construct the sequence. */
  public A229188() {
    super((k, s) -> RING.subtract(s, RING.monomial(k)));
  }
}
