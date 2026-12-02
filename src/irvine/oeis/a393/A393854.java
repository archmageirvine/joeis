package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393854 O.g.f. A(x) satisfies: [x^n] exp( n^5*x - n^4*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393854 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393854() {
    super(5, 4);
  }
}
