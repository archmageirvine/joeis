package irvine.oeis.a317;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A317347 O.g.f. A(x) satisfies [x^n] exp( n^3*x - n*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A317347 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A317347() {
    super(3, 1);
  }
}
