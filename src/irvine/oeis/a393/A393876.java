package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393876 O.g.f. A(x) satisfies: [x^n] exp( n^7*x - n^6*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393876 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393876() {
    super(7, 6);
  }
}
