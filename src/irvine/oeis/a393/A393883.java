package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393883 O.g.f. A(x) satisfies: [x^n] exp( n^8*x - n^3*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393883 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393883() {
    super(8, 3);
  }
}
