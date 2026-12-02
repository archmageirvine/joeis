package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393852 O.g.f. A(x) satisfies: [x^n] exp( n^5*x - n^2*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393852 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393852() {
    super(5, 2);
  }
}
