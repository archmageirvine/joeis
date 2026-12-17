package irvine.oeis.a319;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A319944 O.g.f. A(x) satisfies [x^n] exp( n^5*x - n*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A319944 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A319944() {
    super(5, 1);
  }
}
