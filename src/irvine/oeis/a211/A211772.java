package irvine.oeis.a211;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A211772 Nonprime numbers all of whose divisors are numbers whose decimal digits are in ascending order.
 * @author Georg Fischer
 */
public class A211772 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A211772() {
    super(1, true, n -> !n.isProbablePrime() && orderedDivisors(n, true), Selection.ALL);
  }
}
