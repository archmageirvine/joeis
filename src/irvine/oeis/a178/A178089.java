package irvine.oeis.a178;

import irvine.math.z.Z;

/**
 * A178089 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=0..n-1} A(2^k*x).
 * @author Gregory Morse
 */
public class A178089 extends A178087 {

  /** Construct the sequence. */
  public A178089() {
    super((k, s) -> dilate(s, Z.ONE.shiftLeft(k - 1)));
  }
}
