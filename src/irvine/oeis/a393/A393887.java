package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393887 O.g.f. A(x) satisfies: [x^n] exp( n^8*x - n^7*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393887 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393887() {
    super(8, 7);
  }
}
