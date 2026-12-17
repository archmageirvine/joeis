package irvine.oeis.a190;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A190219 Numbers all of whose divisors have decimal digits in strictly decreasing order.
 * @author Georg Fischer
 */
public class A190219 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A190219() {
    super(1, false, n -> orderedDivisors(n, false), Selection.ALL);
  }
}
