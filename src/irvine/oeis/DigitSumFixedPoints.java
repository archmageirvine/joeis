package irvine.oeis;

import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Fixed points of a sum or absolute alternating sum of decimal digit weights.
 * @author Gregory Morse
 */
public class DigitSumFixedPoints extends FiniteSequence {

  /**
   * Construct the sequence for nonnegative weights.
   * @param offset first index
   * @param first least candidate (0 or 1)
   * @param weight contribution of a digit
   * @param alternating alternate signs
   */
  protected DigitSumFixedPoints(final int offset, final int first, final IntUnaryOperator weight, final boolean alternating) {
    super(offset, FINITE, new Z[0]);
    final int[] weights = new int[10];
    int max = 0;
    for (int d = 0; d < weights.length; ++d) {
      weights[d] = weight.applyAsInt(d);
      max = Math.max(max, weights[d]);
    }
    // Once 10^(k-1) exceeds k times the maximum weight, no longer number can qualify.
    for (long lo = 1, k = 1; lo <= k * max || k == 1; lo *= 10, ++k) {
      final long hi = Math.min(10 * lo - 1, k * max);
      for (long n = k == 1 ? first : lo; n <= hi; ++n) {
        long sum = 0;
        long m = n;
        do {
          sum = weights[(int) (m % 10)] + (alternating ? -sum : sum);
          m /= 10;
        } while (m != 0);
        if (Math.abs(sum) == n) {
          add(Z.valueOf(n));
        }
      }
    }
  }
}
