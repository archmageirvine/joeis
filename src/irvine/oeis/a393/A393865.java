package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393865 O.g.f. A(x) satisfies: [x^n] exp( n^6*x - n^5*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393865 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393865() {
    super(6, 5);
  }
}
