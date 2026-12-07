package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393882 O.g.f. A(x) satisfies: [x^n] exp( n^8*x - n^2*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393882 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393882() {
    super(8, 2);
  }
}
