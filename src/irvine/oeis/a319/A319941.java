package irvine.oeis.a319;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A319941 O.g.f. A(x) satisfies [x^n] exp( n^4*x - n*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A319941 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A319941() {
    super(4, 1);
  }
}
