package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.a178.A178087;

/**
 * A193353 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=1..n} A(k*x)/(1+k*x).
 * @author Gregory Morse
 */
public class A193353 extends A178087 {

  /** Construct the sequence. */
  public A193353() {
    super((k, s) -> RING.divide(dilate(s, Z.valueOf(k)), RING.onePlusXToTheN(Z.valueOf(k), 1)));
  }
}
