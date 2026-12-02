package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393873 O.g.f. A(x) satisfies: [x^n] exp( n^7*x - n^3*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393873 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393873() {
    super(7, 3);
  }
}
