package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Weight distributions of second-order binary Reed-Muller codes and their duals.
 * @author Gregory Morse
 */
public final class ReedMullerWeights {

  private ReedMullerWeights() { }

  /**
   * Count codewords of RM(2,m) in units of its weight divisor.
   * @param m number of variables
   * @return counts from weight zero through the length
   */
  public static Z[] secondOrder(final int m) {
    // Weights in units of 2^(ceil(m/2)-1). For each alternating
    // form of rank 2r, 2^(2r) translates have each noncentral weight.
    final int mid = 1 << (m / 2);
    final Z[] counts = new Z[2 * mid + 1];
    Arrays.fill(counts, Z.ZERO);
    Z balance = Z.ONE.shiftLeft(1 + m + m * (m - 1) / 2);
    Z forms = Z.ONE;
    for (int r = 0; r <= m / 2; ++r) {
      if (r > 0) {
        final int d = m - 2 * r;
        forms = forms.shiftLeft(2 * r - 2).multiply((1L << (d + 2)) - 1).multiply((1L << (d + 1)) - 1).divide((1L << (2 * r)) - 1);
      }
      final Z count = forms.shiftLeft(2 * r);
      counts[mid - (mid >> r)] = count;
      counts[mid + (mid >> r)] = count;
      balance = balance.subtract(count.multiply2());
    }
    counts[mid] = balance;
    return counts;
  }

  /**
   * Count codewords of RM(m-3,m), dual to RM(2,m), at even weights.
   * @param m number of variables
   * @return counts from weight zero through the length
   */
  public static Z[] dual(final int m) {
    final Z[] counts = secondOrder(m);
    final Z[] weights = new Z[(1 << m) + 1];
    Arrays.fill(weights, Z.ZERO);
    final int step = (weights.length - 1) / (counts.length - 1);
    for (int i = 0; i < counts.length; ++i) {
      weights[i * step] = counts[i];
    }
    final Z[] dual = BinaryBchWeightDistribution.macWilliams(weights, 1 + m + m * (m - 1) / 2);
    final Z[] even = new Z[weights.length / 2 + 1];
    for (int i = 0; i < even.length; ++i) {
      even[i] = dual[2 * i];
    }
    return even;
  }
}
