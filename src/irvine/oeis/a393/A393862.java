package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393862 O.g.f. A(x) satisfies: [x^n] exp( n^6*x - n^2*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393862 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393862() {
    super(6, 2);
  }
}
