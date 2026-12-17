package irvine.oeis.a119;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A119252 Odd digits in decreasing order.
 * @author Georg Fischer
 */
public class A119252 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A119252() {
    super(1, false, n -> n.toString().chars().allMatch(c -> (c & 1) == 1), Selection.ALL);
  }
}
