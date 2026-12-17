package irvine.oeis.a190;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A190218 Numbers all of whose divisors are numbers whose decimal digits are in strictly increasing order.
 * @author Georg Fischer
 */
public class A190218 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A190218() {
    super(1, true, n -> orderedDivisors(n, true), Selection.ALL);
  }
}
