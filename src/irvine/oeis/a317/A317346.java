package irvine.oeis.a317;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A317346 O.g.f. A(x) satisfies: [x^n] exp( n^3*x - n^2*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A317346 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A317346() {
    super(3, 2);
  }
}
