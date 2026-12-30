package irvine.oeis.a229;

import irvine.oeis.a178.A178087;

/**
 * A229182 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=1..n} (A(x)^k - x^k).
 * @author Gregory Morse
 */
public class A229182 extends A178087 {

  /** Construct the sequence. */
  public A229182() {
    super((k, s) -> RING.subtract(RING.pow(s, k), RING.monomial(k)));
  }
}
