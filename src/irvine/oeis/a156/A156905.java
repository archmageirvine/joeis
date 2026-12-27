package irvine.oeis.a156;

import irvine.oeis.a132.A132695;

/**
 * A156905 G.f. A(x) satisfies: A(x) = 1 + x*Sum_{n&gt;=0} log( A(4^n*x) )^n / n!.
 * @author Gregory Morse
 */
public class A156905 extends A132695 {

  /** Construct the sequence. */
  public A156905() {
    super(4, 1, 1);
  }
}
