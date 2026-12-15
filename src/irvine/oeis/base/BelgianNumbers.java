package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * Numbers reached from a given digit by repeatedly adding the digits of the number in order.
 * @author Gregory Morse
 */
public class BelgianNumbers extends FilterNumberSequence {

  /**
   * Construct the sequence.
   * @param start starting digit
   */
  protected BelgianNumbers(final int start) {
    super(1, start, n -> (starts(n) & (1 << start)) != 0);
  }

  /**
   * Return the starting digits from which the number is reached.
   * @param n nonnegative number
   * @return bit mask of possible starts
   */
  public static int starts(final long n) {
    if (n == 0) {
      return 1;
    }
    // A complete pass adds the digit sum. Each proper prefix gives one residue class of starts.
    final int sum = Functions.DIGIT_SUM.i(n);
    long remaining = n;
    int mask = 0;
    for (final char c : Long.toString(n).toCharArray()) {
      for (long k = remaining % sum; k <= 9 && k <= remaining; k += sum) {
        mask |= 1 << k;
      }
      remaining -= c - '0';
    }
    return mask;
  }
}
