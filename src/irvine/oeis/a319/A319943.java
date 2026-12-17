package irvine.oeis.a319;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A319943 O.g.f. A(x) satisfies: [x^n] exp( n^4*x - n^3*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A319943 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A319943() {
    super(4, 3);
  }
}
