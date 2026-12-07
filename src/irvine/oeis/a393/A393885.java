package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393885 O.g.f. A(x) satisfies: [x^n] exp( n^8*x - n^5*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393885 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393885() {
    super(8, 5);
  }
}
