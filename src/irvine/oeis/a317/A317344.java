package irvine.oeis.a317;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A317344 O.g.f. A(x) satisfies [x^n] exp( n^2*x - n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A317344 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A317344() {
    super(2, 1);
  }
}
