package irvine.oeis.a274;

import irvine.oeis.base.DigitEdits;
import irvine.oeis.base.DigitSetRows;

/**
 * A274945 The Staircase Sequence: numbers with at least three digits and with the property that the sum of the squares of the first and last digits equals the number obtained when the first and last digits are deleted.
 * @author Gregory Morse
 */
public class A274945 extends DigitSetRows {

  /**
   * Construct the sequence.
   * @param exponent power applied to end digits
   */
  protected A274945(final int exponent) {
    super(1, n -> DigitEdits.endPowerRows(n + 1, exponent));
  }

  /** Construct the sequence. */
  public A274945() {
    this(2);
  }
}
