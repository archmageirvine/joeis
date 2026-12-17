package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Compare an integer with the digit sum of a fixed power.
 * @author Gregory Morse
 */
public class DigitSumPowers extends FiniteSequence {

  /** Select the reported values. */
  protected enum Output {
    /** Report k when the digit sum is at least k. */
    AT_LEAST,
    /** Report k on equality. */
    EQUAL,
    /** Report the power on equality. */
    POWER
  }

  protected DigitSumPowers(final int offset, final int exponent, final Output output) {
    super(offset, FINITE, new Z[0]);
    // For d-digit k, the digit sum of k^e is at most 9ed.
    for (long k = 0; k <= 9L * exponent * Functions.DIGIT_LENGTH.i(k); ++k) {
      final Z power = Z.valueOf(k).pow(exponent);
      final long sum = Functions.DIGIT_SUM.l(power);
      if (sum == k || (output == Output.AT_LEAST && sum > k)) {
        add(output == Output.POWER ? power : Z.valueOf(k));
      }
    }
  }
}
