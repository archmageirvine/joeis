package irvine.oeis.cons;

import java.math.BigDecimal;

import irvine.oeis.FiniteSequence;

/**
 * Significant digits of a positive terminating decimal, including all integer digits.
 * @author Gregory Morse
 */
public class FiniteDecimalSequence extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param value exact positive decimal
   */
  protected FiniteDecimalSequence(final BigDecimal value) {
    super(value.precision() - value.scale(), FINITE, digits(value));
  }

  private static int[] digits(final BigDecimal value) {
    final BigDecimal reduced = value.stripTrailingZeros();
    return reduced.setScale(Math.max(0, reduced.scale())).unscaledValue().toString().chars().map(c -> c - '0').toArray();
  }
}
