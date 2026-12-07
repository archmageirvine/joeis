package irvine.oeis.cons;

/**
 * Limiting power ratios for selected complementary Fibonacci-type recurrences.
 * @author Gregory Morse
 */
public class ComplementaryPowerRatioSequence extends ComplementaryRecurrenceConstant {

  /**
   * Construct the decimal expansion.
   * @param offset published OEIS offset
   * @param linear coefficient of the preceding term
   * @param first a(0)
   * @param second a(1)
   * @param complement initial terms of the complement
   * @param forcing additive term in the recurrence
   */
  protected ComplementaryPowerRatioSequence(final int offset, final int linear, final int first, final int second,
                                        final int[] complement, final Forcing forcing) {
    super(offset, linear, first, second, complement, forcing, true);
  }
}
