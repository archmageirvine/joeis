package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A280983 The complete list of numbers k such that precisely half of the numbers from 1 to k contain consecutive repeated digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A280983 extends FiniteSequence {

  // Count positive integers up to n without equal adjacent digits.
  private static long avoiding(final long n) {
    final String s = Long.toString(n);
    long count = 0;
    long suffixes = 1;
    for (int k = 1; k < s.length(); ++k) {
      suffixes *= 9;
      count += suffixes;
    }
    int previous = 0;
    for (int k = 0; k < s.length(); ++k) {
      final int d = s.charAt(k) - '0';
      count += (previous < d ? d - 1 : d) * suffixes;
      if (d == previous) {
        return count;
      }
      previous = d;
      suffixes /= 9;
    }
    return count + 1;
  }

  /** Construct the sequence. */
  public A280983() {
    super(1, FINITE, new Z[0]);
    // Below 10^12 exactly 9 + ... + 9^12 positive numbers have no repeats.
    // The excess of numbers with repeats then exceeds 9^12, the maximum
    // loss on each subsequent block of size 10^12, whose net gain is positive.
    long n = 1;
    while (n < 1000000000000L) {
      final long excess = n - 2 * avoiding(n);
      if (excess == 0) {
        add(Z.valueOf(n));
      }
      // A single step changes the excess by exactly one.
      n += Math.max(1, Math.abs(excess));
    }
  }
}
