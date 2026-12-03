package irvine.oeis.cons;

/**
 * Absolute ratio sums for selected complementary Fibonacci-type recurrences.
 * @author Gregory Morse
 */
public class ComplementaryRatioSumSequence extends ComplementaryRecurrenceConstant {

  /**
   * Construct the decimal expansion.
   * @param offset published OEIS offset
   * @param linear coefficient of the preceding term
   * @param first a(0)
   * @param second a(1)
   * @param complement initial terms of the complement
   * @param forcing additive term in the recurrence
   */
  protected ComplementaryRatioSumSequence(final int offset, final int linear, final int first, final int second,
                                        final int[] complement, final Forcing forcing) {
    super(offset, linear, first, second, complement, forcing, false);
  }
}
