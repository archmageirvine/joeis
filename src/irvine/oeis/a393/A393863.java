package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393863 O.g.f. A(x) satisfies: [x^n] exp( n^6*x - n^3*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393863 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393863() {
    super(6, 3);
  }
}
