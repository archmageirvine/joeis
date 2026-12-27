package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A328773 Irregular triangle read by rows: T(n,k) is the number of colored digraphs on n nodes with color scheme given by the partitions of n in canonical ordering.
 * @author Gregory Morse
 */
public class A328773 extends Sequence0 {

  private int mN = -1;
  private IntegerPartition mPartitions;

  private static Z count(final int[] sizes, final int index, final int[] cycles, final int used, final long edges) {
    if (index == sizes.length) {
      return Z.ONE.shiftLeft(edges);
    }
    final IntegerPartition partitions = new IntegerPartition(sizes[index]);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      int pos = used;
      long orbits = edges;
      for (final int length : p) {
        // Within a cycle only the nonzero displacements give arcs.
        orbits += length - 1;
        for (int j = 0; j < pos; ++j) {
          orbits += 2L * Functions.GCD.i(length, cycles[j]);
        }
        cycles[pos++] = length;
      }
      sum = sum.add(IntegerPartition.permCount(p).multiply(count(sizes, index + 1, cycles, pos, orbits)));
    }
    return sum.divide(Functions.FACTORIAL.z(sizes[index]));
  }

  /**
   * Count digraphs up to permutations within each color class.
   * @param sizes sizes of the nonempty color classes
   * @return number of digraphs
   */
  public static Z count(final int[] sizes) {
    return count(sizes, 0, new int[Functions.SUM.i(sizes)], 0, 0);
  }

  @Override
  public Z next() {
    int[] p;
    while (mPartitions == null || (p = mPartitions.next()) == null) {
      mPartitions = new IntegerPartition(++mN);
    }
    return count(p);
  }
}
