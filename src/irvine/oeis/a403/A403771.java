package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A403771 Positive integers k such that there is at least one integer partition of k with exactly k distinct permutations.
 * @author Gregory Morse
 */
public class A403771 extends FilterNumberSequence {

  // Choose the multiplicity m of the smallest part. The other parts are larger.
  private static boolean exists(final long sum, final long min, final long length, final long target) {
    if (target == 1) {
      return sum % length == 0 && sum / length >= min;
    }
    for (long m = 1; m < length; ++m) {
      final long c = Binomial.binomial(length, m).min(Z.valueOf(target + 1)).longValueExact();
      if (target % c == 0) {
        for (long k = min; k * length + length - m <= sum; ++k) {
          if (exists(sum - k * m, k + 1, length - m, target / c)) {
            return true;
          }
        }
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A403771() {
    super(1, n -> {
      if (n == 1) {
        return true;
      }
      // A split (1, length-1) has only length permutations and sum > length.
      for (long length = 3; length * (length - 1) / 2 <= n; ++length) {
        if (exists(n, 1, length, n)) {
          return true;
        }
      }
      return false;
    });
  }
}
