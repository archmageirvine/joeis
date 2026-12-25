package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Count specified part sizes in all unrestricted partitions of an integer.
 * @author Gregory Morse
 */
public final class PartitionPartCounts {

  private PartitionPartCounts() { }

  /**
   * Total multiplicity of one part size over the partitions of n.
   * @param n partition size
   * @param k part size
   * @return the total
   */
  public static Z count(final int n, final int k) {
    Z total = Z.ZERO;
    for (int j = n - k; k > 0 && j >= 0; j -= k) {
      total = total.add(Functions.PARTITIONS.z(j));
    }
    return total;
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

  /**
   * Count Fibonacci parts, or sum their sizes, in all partitions of n.
   * @param n partition size
   * @param weighted give each part its size as weight
   * @return the sum
   */
  public static Z fibonacci(final int n, final boolean weighted) {
    Z total = Z.ZERO;
    long k = 1;
    long next = 2;
    while (k <= n) {
      final Z c = count(n, (int) k);
      total = total.add(weighted ? c.multiply(k) : c);
      final long t = k + next;
      k = next;
      next = t;
    }
    return total;
  }
}
