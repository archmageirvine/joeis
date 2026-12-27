package irvine.oeis.a181;

import irvine.oeis.a132.A132695;

/**
 * A181588 G.f. satisfies: A(x) = 1 + x*Sum_{n&gt;=0} log( A(2^n*x) )^n/(2^n*n!).
 * @author Gregory Morse
 */
public class A181588 extends A132695 {

  /** Construct the sequence. */
  public A181588() {
    super(2, 1, 2);
  }
}
