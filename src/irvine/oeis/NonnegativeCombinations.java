package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Nonnegative linear combinations of a subset of positive integers.
 * @author Gregory Morse
 */
public final class NonnegativeCombinations {

  private NonnegativeCombinations() { }

  /**
   * Include all multiples of a new generator in a set of attainable sums.
   * @param sums bit mask of attainable sums, initially 1
   * @param part new generator
   * @param n maximum sum of interest
   * @return updated mask (bits above n are unspecified)
   */
  public static Z include(final Z sums, final int part, final int n) {
    if (part <= 0) {
      throw new IllegalArgumentException();
    }
    Z res = sums;
    for (long d = part; d <= n; d *= 2) {
      res = res.or(res.shiftLeft(d));
    }
    return res;
  }

  private static Z count(final int n, final int limit, final int k, final int part, final Z sums) {
    if (sums.testBit(n) || k > limit - part + 1) {
      return Z.ZERO;
    }
    if (k == 0) {
      return Z.ONE;
    }
    if (part > n / 2) {
      // At most one remaining generator can contribute to a sum of n.
      int free = limit - part + 1;
      for (int j = Math.max(0, n - limit); j <= n - part; ++j) {
        if (sums.testBit(j)) {
          --free;
        }
      }
      return k < 0 ? Z.ONE.shiftLeft(free) : Functions.BINOMIAL.z(free, k);
    }
    return count(n, limit, k, part + 1, sums)
      .add(count(n, limit, k < 0 ? k : k - 1, part + 1, include(sums, part, n)));
  }

  /**
   * Count subsets of 1 through limit which cannot generate n.
   * @param n target
   * @param limit largest available generator, at least floor(n/2)
   * @param k subset size, or -1 for unrestricted size
   * @return number of subsets
   */
  public static Z avoiding(final int n, final int limit, final int k) {
    if (n < 0 || limit < n / 2 || k < -1) {
      throw new IllegalArgumentException();
    }
    return count(n, limit, k, 1, Z.ONE);
  }
}
