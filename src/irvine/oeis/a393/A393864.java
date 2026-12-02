package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393864 O.g.f. A(x) satisfies: [x^n] exp( n^6*x - n^4*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393864 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393864() {
    super(6, 4);
  }
}
