package irvine.oeis.a385;

import irvine.oeis.a178.A178087;

/**
 * A385906 G.f. satisfies A(x) = Sum_{n&gt;=0} x^n * Product_{k=0..n} (1 + a(1)*x + a(2)*x^2 + a(3)*x^3 + ... + a(k)*x^k).
 * @author Gregory Morse
 */
public class A385906 extends A178087 {

  /** Construct the sequence. */
  public A385906() {
    super((k, s) -> RING.truncate(s, k));
  }
}
