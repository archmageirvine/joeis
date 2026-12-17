package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Numbers which together with a specified multiple use each required digit once.
 * @author Gregory Morse
 */
public class PandigitalPairs extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param multiplier positive multiplier
   * @param zeroless use 1 to 9 rather than 0 to 9
   */
  public PandigitalPairs(final long multiplier, final boolean zeroless) {
    super(1, FINITE, new Z[0]);
    final long limit = zeroless ? 1000000000 : 10000000000L;
    if (multiplier <= 0) {
      throw new IllegalArgumentException();
    }
    // With d digits in k, the multiple must have exactly 9-d or 10-d digits.
    for (long start = 1, end = limit / 10; start < end && multiplier < end; start *= 10, end /= 10) {
      final long lo = Math.max(start, (end / 10 - 1) / multiplier + 1);
      final long hi = Math.min(10 * start - 1, (end - 1) / multiplier);
      for (long k = lo; k <= hi; ++k) {
        if ((Functions.SYNDROME.i(k) | Functions.SYNDROME.i(multiplier * k)) == (zeroless ? 1022 : 1023)) {
          add(Z.valueOf(k));
        }
      }
    }
  }
}
