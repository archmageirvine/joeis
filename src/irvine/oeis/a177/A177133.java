package irvine.oeis.a177;

import irvine.oeis.a173.A173437;

/**
 * A177133 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} A(x)^(n^2)/x^(n^2-n).
 * @author Gregory Morse
 */
public class A177133 extends A173437 {

  /** Construct the sequence. */
  public A177133() {
    super(true);
  }
}
