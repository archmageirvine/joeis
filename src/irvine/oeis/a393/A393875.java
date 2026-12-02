package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393875 O.g.f. A(x) satisfies: [x^n] exp( n^7*x - n^5*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393875 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393875() {
    super(7, 5);
  }
}
