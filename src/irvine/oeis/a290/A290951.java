package irvine.oeis.a290;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A290951 Positive integers with digits in decreasing order that differ by 2.
 * @author Georg Fischer
 */
public class A290951 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A290951() {
    super(1, false, n -> !n.isZero() && spaced(n, -2), Selection.ALL);
  }
}
