package irvine.oeis.a119;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A119260 Numbers with even decimal digits in increasing order.
 * @author Georg Fischer
 */
public class A119260 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A119260() {
    super(1, true, n -> n.toString().chars().allMatch(c -> (c & 1) == 0), Selection.ALL);
  }
}
