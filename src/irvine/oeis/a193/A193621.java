package irvine.oeis.a193;

import irvine.oeis.a026.A026255;
import irvine.oeis.a190.A190270;

/**
 * A193621 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n * A(x)^A026255(n).
 * @author Gregory Morse
 */
public class A193621 extends A190270 {

  /** Construct the sequence. */
  public A193621() {
    super(new A026255());
  }
}
