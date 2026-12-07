package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393872 O.g.f. A(x) satisfies: [x^n] exp( n^7*x - n^2*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393872 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393872() {
    super(7, 2);
  }
}
