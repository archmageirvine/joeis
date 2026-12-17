package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393871 O.g.f. A(x) satisfies [x^n] exp( n^7*x - n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393871 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393871() {
    super(7, 1);
  }
}
