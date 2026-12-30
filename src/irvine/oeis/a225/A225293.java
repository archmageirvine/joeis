package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.a178.A178087;

/**
 * A225293 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^n / Product_{k=1..n} (1 - k*x).
 * @author Gregory Morse
 */
public class A225293 extends A178087 {

  /** Construct the sequence. */
  public A225293() {
    super((k, s) -> RING.divide(s, RING.oneMinusXToTheN(Z.valueOf(k), 1)));
  }
}
