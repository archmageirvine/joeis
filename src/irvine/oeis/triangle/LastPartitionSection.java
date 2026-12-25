package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts for the final section of the modular table of integer partitions.
 * @author Gregory Morse
 */
public final class LastPartitionSection {

  private LastPartitionSection() { }

  private static Z withoutOnes(final int n) {
    return n == 0 ? Z.ONE : Functions.PARTITIONS.z(n).subtract(Functions.PARTITIONS.z(n - 1));
  }

  /**
   * Count occurrences of the part k in the last section for n.
   * @param n partition size
   * @param k part size
   * @return the number of occurrences
   */
  public static Z count(final int n, final int k) {
    if (k < 1 || k > n) {
      return Z.ZERO;
    }
    if (k == 1) {
      return Functions.PARTITIONS.z(n - 1);
    }
    // At least j copies of k correspond to a partition of n-j*k without ones.
    Z total = Z.ZERO;
    for (int r = n - k; r >= 0; r -= k) {
      total = total.add(withoutOnes(r));
    }
    return total;
  }

  /**
   * Count the zones containing the part k, irrespective of multiplicity.
   * @param n partition size
   * @param k part size
   * @return the number of zones
   */
  public static Z zones(final int n, final int k) {
    return k < 2 || k > n ? count(n, k) : withoutOnes(n - k);
  }

  /**
   * Sum the (optionally weighted) part counts over an interval.
   * @param n partition size
   * @param first smallest part size
   * @param last largest part size
   * @param step stride between part sizes
   * @param weighted give each part its size as weight
   * @return the sum
   */
  public static Z sum(final int n, final int first, final int last, final int step, final boolean weighted) {
    Z total = Z.ZERO;
    for (int k = first; k <= last; k += step) {
      final Z c = count(n, k);
      total = total.add(weighted ? c.multiply(k) : c);
    }
    return total;
  }
}
