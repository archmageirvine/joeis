package irvine.oeis.a198;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a055.A055089;

/**
 * A198380 Cycle type of the n-th finite permutation represented by index number of A194602.
 * @author Gregory Morse
 */
public class A198380 extends A055089 {

  /**
   * Return the zero-based index of a partition in A194602.
   * @param sizes block sizes in nondecreasing order
   * @return partition index
   */
  public static Z rank(final int[] sizes) {
    final IntegerPartition partitions = new IntegerPartition(Arrays.stream(sizes).sum());
    long rank = 0;
    int[] p;
    while ((p = partitions.next()) != null) {
      for (int j = 0; j < sizes.length; ++j) {
        final int v = p[p.length - 1 - j];
        if (v != sizes[j]) {
          if (v < sizes[j]) {
            ++rank;
          }
          break;
        }
      }
    }
    return Z.valueOf(rank);
  }

  @Override
  public Z next() {
    if (mReverseColex.isEmpty()) {
      step();
    }
    final int[] p = mReverseColex.pollFirst();
    final int[] sizes = new int[p.length];
    int count = 0;
    for (int k = 0; k < p.length; ++k) {
      if (p[k] >= 0) {
        int i = k;
        while (p[i] >= 0) {
          final int j = p[i];
          p[i] = -1;
          i = j;
          ++sizes[count];
        }
        ++count;
      }
    }
    Arrays.sort(sizes, 0, count);
    return rank(Arrays.copyOf(sizes, count));
  }
}
