package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393853 O.g.f. A(x) satisfies: [x^n] exp( n^5*x - n^3*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393853 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393853() {
    super(5, 3);
  }
}
