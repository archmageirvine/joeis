package irvine.oeis.a119;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A119253 Odd digits in increasing order.
 * @author Georg Fischer
 */
public class A119253 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A119253() {
    super(1, true, n -> n.toString().chars().allMatch(c -> (c & 1) == 1), Selection.ALL);
  }
}
