package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.a178.A178087;

/**
 * A230316 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=1..n} A(2^k*x).
 * @author Gregory Morse
 */
public class A230316 extends A178087 {

  /** Construct the sequence. */
  public A230316() {
    super((k, s) -> dilate(s, Z.ONE.shiftLeft(k)));
  }
}
