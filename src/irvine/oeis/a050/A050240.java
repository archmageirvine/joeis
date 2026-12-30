package irvine.oeis.a050;

import java.util.Arrays;

import irvine.oeis.FilterNumberSequence;

/**
 * A050240 Handsome numbers (A007532) representable as a sum of any positive powers of their digits in exactly two distinct ways, not counting different powers of duplicated digits as distinct.
 * @author Gregory Morse
 */
public class A050240 extends FilterNumberSequence {

  private static int count(final char[] digits, final int pos, final long remaining, final long min) {
    if (pos == digits.length) {
      return remaining == 0 ? 1 : 0;
    }
    final int d = digits[pos] - '0';
    if (d < 2) {
      return remaining < d ? 0 : count(digits, pos + 1, remaining - d, 0);
    }
    // Require nondecreasing powers within each group of equal digits.
    int ways = 0;
    long power = pos > 0 && digits[pos - 1] == digits[pos] ? min : d;
    while (power <= remaining) {
      ways += count(digits, pos + 1, remaining - power, power);
      if (ways > 2 || power > remaining / d) {
        break;
      }
      power *= d;
    }
    return ways;
  }

  /** Construct the sequence. */
  public A050240() {
    super(1, 1, n -> {
      final char[] digits = n.toString().toCharArray();
      Arrays.sort(digits);
      return count(digits, 0, n, 0) == 2;
    });
  }
}
