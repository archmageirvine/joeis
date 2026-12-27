package irvine.oeis.base;

import java.util.function.LongPredicate;

/**
 * Least positive integers satisfying digit-set constraints and a predicate.
 * @author Gregory Morse
 */
public final class DigitSetMinimum {

  private DigitSetMinimum() {
  }

  private static long search(final long n, final int left, final int missing, final int allowed, final LongPredicate test) {
    if (left == 0) {
      return test.test(n) ? n : 0;
    }
    // When all remaining positions are needed, only missing digits can occur.
    final int choices = Integer.bitCount(missing) == left ? missing : allowed;
    for (int bits = n == 0 ? choices & ~1 : choices; bits != 0; bits &= bits - 1) {
      final int d = Integer.numberOfTrailingZeros(bits);
      final long t = search(10 * n + d, left - 1, missing & ~(1 << d), allowed, test);
      if (t != 0) {
        return t;
      }
    }
    return 0;
  }

  /**
   * Search in numerical order, without leading zeros.
   * @param mask required digits as bits
   * @param exact whether to forbid digits outside the mask
   * @param test additional condition
   * @return the least matching number
   */
  public static long least(final int mask, final boolean exact, final LongPredicate test) {
    for (int len = Math.max(1, Integer.bitCount(mask)); len <= 18; ++len) {
      final long t = search(0, len, mask, exact ? mask : 1023, test);
      if (t != 0) {
        return t;
      }
    }
    throw new UnsupportedOperationException();
  }
}
