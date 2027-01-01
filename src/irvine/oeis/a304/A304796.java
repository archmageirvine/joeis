package irvine.oeis.a304;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A304796 Number of special sums of integer partitions of n.
 * @author Gregory Morse
 */
public class A304796 extends Sequence0 {

  private int mN = -1;

  /**
   * Count submultisets by sum, saturating at two representations.
   * @param p partition
   * @param n total
   * @return saturated counts
   */
  public static int[] counts(final int[] p, final int n) {
    final int[] ways = new int[n + 1];
    ways[0] = 1;
    int total = 0;
    for (int i = 0; i < p.length; ) {
      final int start = i;
      final int part = p[i++];
      while (i < p.length && p[i] == part) {
        ++i;
      }
      final int weight = (i - start) * part;
      for (int j = total; j >= 0; --j) {
        if (ways[j] != 0) {
          for (int k = j + part; k <= j + weight; k += part) {
            ways[k] = Math.min(2, ways[k] + ways[j]);
          }
        }
      }
      total += weight;
    }
    return ways;
  }

  @Override
  public Z next() {
    return IntegerPartition.iterate(++mN, Z.ZERO, (sum, p) -> {
      int count = 0;
      for (final int w : counts(p, mN)) {
        if (w == 1) {
          ++count;
        }
      }
      return sum.add(count);
    });
  }
}
