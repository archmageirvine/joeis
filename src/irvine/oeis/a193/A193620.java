package irvine.oeis.a193;

import irvine.oeis.a026.A026250;
import irvine.oeis.a190.A190270;

/**
 * A193620 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n * A(x)^A026250(n).
 * @author Gregory Morse
 */
public class A193620 extends A190270 {

  /** Construct the sequence. */
  public A193620() {
    super(new A026250());
  }
}
