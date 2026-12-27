package irvine.oeis.a166;

import irvine.oeis.base.DigitEdits;
import irvine.oeis.base.DigitSetRows;

/**
 * A166352 Table read by rows where row n contains the sorted digits of the integers 0 through n.
 * @author Gregory Morse
 */
public class A166352 extends DigitSetRows {

  /** Construct the sequence. */
  public A166352() {
    super(0, DigitEdits::sortedInitialDigits);
  }
}
