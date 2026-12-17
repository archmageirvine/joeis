package irvine.oeis.a319;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A319942 O.g.f. A(x) satisfies: [x^n] exp( n^4*x - n^2*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A319942 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A319942() {
    super(4, 2);
  }
}
