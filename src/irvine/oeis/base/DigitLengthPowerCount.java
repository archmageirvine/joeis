package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Counts decimal integers of a given digit length that are powers of a fixed exponent.
 * @author Gregory Morse
 */
public class DigitLengthPowerCount extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param exponent positive exponent
   */
  public DigitLengthPowerCount(final int exponent) {
    super(1, n -> count(n, exponent));
  }

  /**
   * Count powers in the specified digit interval, including zero as a one-digit number.
   * @param digits positive digit length
   * @param exponent positive exponent
   * @return the number of powers
   */
  public static Z count(final long digits, final int exponent) {
    final Z lower = Z.TEN.pow(digits - 1);
    final Z upperRoot = lower.multiply(10).subtract(1).root(exponent);
    return digits == 1 ? upperRoot.add(1) : upperRoot.subtract(lower.subtract(1).root(exponent));
  }
}
