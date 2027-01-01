package irvine.oeis.a140;

import irvine.oeis.FilterNumberSequence;

/**
 * A140110 Numbers n such that for all divisors of n, ratios of 2 consecutive divisors of n will always reduce to lowest terms as a ratio of consecutive integers.
 * @author Gregory Morse
 */
public class A140110 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A140110() {
    super(1, 1, n -> {
      // Complementary divisors reverse the same ratios. Include the central pair.
      long prev = 1;
      for (long d = 2; d <= n / d; ++d) {
        // The next gap must divide prev, hence cannot exceed it.
        if (d > 2 * prev) {
          return false;
        }
        if (n % d == 0) {
          if (prev % (d - prev) != 0) {
            return false;
          }
          prev = d;
        }
      }
      final long other = n / prev;
      return other == prev || prev % (other - prev) == 0;
    });
  }
}
