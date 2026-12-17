package irvine.oeis.a290;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A290950 Positive integers whose digits are in increasing order and whose successive digits differ by exactly 2.
 * @author Georg Fischer
 */
public class A290950 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A290950() {
    super(1, true, n -> !n.isZero() && spaced(n, 2), Selection.ALL);
  }
}
