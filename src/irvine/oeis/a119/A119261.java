package irvine.oeis.a119;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A119261 Numbers with even decimal digits in decreasing order.
 * @author Georg Fischer
 */
public class A119261 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A119261() {
    super(1, false, n -> n.toString().chars().allMatch(c -> (c & 1) == 0), Selection.ALL);
  }
}
