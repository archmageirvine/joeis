package irvine.oeis.a366;

import irvine.oeis.a132.A132695;

/**
 * A366226 O.g.f. A(x) satisfies: A(x) = 1 + x*Sum_{n&gt;=0} 2^n * log( A(3^n*x) )^n / n!.
 * @author Gregory Morse
 */
public class A366226 extends A132695 {

  /** Construct the sequence. */
  public A366226() {
    super(3, 2, 1);
  }
}
