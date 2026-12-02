package irvine.oeis.a393;

import irvine.oeis.ImplicitExponentialSequence;

/**
 * A393884 O.g.f. A(x) satisfies: [x^n] exp( n^8*x - n^4*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393884 extends ImplicitExponentialSequence {

  /** Construct the sequence. */
  public A393884() {
    super(8, 4);
  }
}
