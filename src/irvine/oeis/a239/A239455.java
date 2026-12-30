package irvine.oeis.a239;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A239455 Number of Look-and-Say partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239455 extends Sequence0 {

  private int mN = -1;

  /**
   * Exchange parts and multiplicities, merging equal parts of the image.
   * @param n number to partition
   * @return the distinct images in decreasing lexicographic order
   */
  protected static Set<int[]> images(final int n) {
    final Set<int[]> images = new TreeSet<>((a, b) -> Arrays.compare(b, a));
    final IntegerPartition partitions = new IntegerPartition(n);
    final int[] counts = new int[n + 1];
    int[] p;
    while ((p = partitions.next()) != null) {
      int size = 0;
      int max = 0;
      for (int i = 0; i < p.length; ) {
        final int start = i;
        final int d = p[i++];
        while (i < p.length && p[i] == d) {
          ++i;
        }
        counts[i - start] += d;
        max = Math.max(max, i - start);
        size += d;
      }
      final int[] image = new int[size];
      int pos = 0;
      for (int k = max; k > 0; --k) {
        Arrays.fill(image, pos, pos + counts[k], k);
        pos += counts[k];
        counts[k] = 0;
      }
      images.add(image);
    }
    return images;
  }

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ZERO : Z.valueOf(images(mN).size());
  }
}
