package irvine.oeis.a366;

import irvine.oeis.a132.A132695;

/**
 * A366227 O.g.f. A(x) satisfies: A(x) = 1 + x*Sum_{n&gt;=0} 3^n * log( A(2^n*x) )^n / n!.
 * @author Gregory Morse
 */
public class A366227 extends A132695 {

  /** Construct the sequence. */
  public A366227() {
    super(2, 3, 1);
  }
}
