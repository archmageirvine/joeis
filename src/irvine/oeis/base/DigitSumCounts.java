package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Distribution of digit sums for fixed-length decimal strings or numbers.
 * @author Gregory Morse
 */
public class DigitSumCounts extends FiniteSequence {

  private static Z[] counts(final int digits, final int first) {
    if (digits < 1) {
      throw new IllegalArgumentException();
    }
    final Z[] counts = new Z[9 * digits + 1 - first];
    Arrays.fill(counts, Z.ZERO);
    Arrays.fill(counts, 0, 10 - first, Z.ONE);
    // Append a digit, working backwards to retain the previous coefficients.
    for (int k = 2; k <= digits; ++k) {
      for (int s = 9 * k - first; s > 0; --s) {
        for (int d = 1; d <= Math.min(9, s); ++d) {
          counts[s] = counts[s].add(counts[s - d]);
        }
      }
    }
    return counts;
  }

  /**
   * Construct the sequence.
   * @param digits number of decimal digits
   * @param leadingZeros whether leading zeros are allowed
   */
  public DigitSumCounts(final int digits, final boolean leadingZeros) {
    super(leadingZeros ? 0 : 1, FINITE, counts(digits, leadingZeros ? 0 : 1));
  }
}
