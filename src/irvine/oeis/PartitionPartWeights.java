package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Weighted occurrences of part sizes in all partitions of an integer.
 * @author Gregory Morse
 */
public final class PartitionPartWeights {

  private PartitionPartWeights() { }

  /**
   * Sum the specified powers of all parts.
   * @param n integer being partitioned
   * @param exponent exponent of the part sizes
   * @return weighted sum
   */
  public static Z powerSum(final long n, final long exponent) {
    Z result = Z.ZERO;
    for (long k = 1; k <= n; ++k) {
      result = result.add(Functions.PARTITIONS.z(n - k).multiply(Functions.SIGMA.z(exponent, k)));
    }
    return result;
  }

  /**
   * Sum the distinct part sizes having exactly the given multiplicity.
   * @param n integer being partitioned
   * @param m multiplicity, including absent parts at zero
   * @return sum over sizes 1 through n and over all partitions
   */
  public static Z multiplicitySum(final int n, final int m) {
    Z result = Z.ZERO;
    for (int k = 1; k <= (m == 0 ? n : n / m); ++k) {
      final long rest = n - (long) k * m;
      result = result.add(Functions.PARTITIONS.z(rest).subtract(Functions.PARTITIONS.z(rest - k)).multiply(k));
    }
    return result;
  }
}
