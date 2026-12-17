package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Weight distributions determined by the distance and divisibility of a self-dual code.
 * @author Gregory Morse
 */
public class SelfDualWeightDistribution extends FiniteSequence {

  /** Modification at one coordinate of a transitive code. */
  protected enum Mode {
    /** Use the original code. */
    FULL,
    /** Delete one coordinate. */
    PUNCTURE,
    /** Restrict to words zero in one coordinate, then delete it. */
    SHORTEN
  }

  private static Z product(final int k, final int skip, final int d, final int max, final int step) {
    Z prod = Z.ONE;
    for (int j = d; j <= max; j += step) {
      if (j != skip) {
        prod = prod.multiply(k - j);
      }
    }
    return prod;
  }

  // Any d-1 coordinates are uniform. Thus polynomials of degree below d
  // have the same mean as for the binomial distribution. Interpolate on
  // the unknown weights, removing the zero word and binary all-ones word.
  private static Z[] distribution(final int q, final int n, final int d, final int step, final Z minimum) {
    final int first = minimum == null ? d : d + step;
    final int max = q == 2 ? n - first : n;
    if ((max - first) / step >= d) {
      throw new IllegalArgumentException();
    }
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    if (q == 2) {
      counts[n] = Z.ONE;
    }
    if (minimum != null) {
      if (q != 2 || d * 2 >= n) {
        throw new IllegalArgumentException();
      }
      counts[d] = minimum;
      counts[n - d] = minimum;
    }
    final Z size = Z.valueOf(q).pow(n / 2);
    for (int w = first; w <= max; w += step) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        sum = sum.add(Binomial.binomial(n, k).multiply(Z.valueOf(q - 1).pow(k)).multiply(product(k, w, first, max, step)));
      }
      sum = sum.divide(size).subtract(product(0, w, first, max, step));
      if (q == 2) {
        sum = sum.subtract(product(n, w, first, max, step));
      }
      if (minimum != null) {
        sum = sum.subtract(minimum.multiply(product(d, w, first, max, step).add(product(n - d, w, first, max, step))));
      }
      counts[w] = sum.divide(product(w, w, first, max, step));
    }
    return counts;
  }

  /**
   * Construct the distribution.
   * @param q alphabet size
   * @param n length
   * @param d minimum distance
   * @param step divisor of all weights
   * @param stride spacing of reported weights
   * @param mode coordinate operation
   */
  protected SelfDualWeightDistribution(final int q, final int n, final int d, final int step, final int stride, final Mode mode) {
    this(q, n, d, step, stride, mode, null);
  }

  // A known minimum-weight multiplicity also fixes its complement in the binary case.
  protected SelfDualWeightDistribution(final int q, final int n, final int d, final int step, final int stride, final Mode mode, final Z minimum) {
    super(0, FINITE, new Z[0]);
    final Z[] counts = distribution(q, n, d, step, minimum);
    final int last = mode == Mode.SHORTEN ? n - d : mode == Mode.FULL ? n : n - 1;
    for (int k = 0; k <= last; k += stride) {
      if (mode == Mode.FULL) {
        add(counts[k]);
      } else {
        final Z same = counts[k].multiply(n - k);
        add((mode == Mode.SHORTEN ? same : same.add(counts[k + 1].multiply(k + 1))).divide(n));
      }
    }
  }
}
