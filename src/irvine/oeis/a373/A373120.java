package irvine.oeis.a373;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A373120 Number of distinct possible binary ranks of integer partitions of n, where the binary rank of a partition y is given by Sum_i 2^(y_i-1).
 * @author Gregory Morse
 */
public class A373120 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final Set<Z> ranks = new HashSet<>();
    final IntegerPartition ip = new IntegerPartition(++mN);
    int[] p;
    while ((p = ip.next()) != null) {
      Z rank = Z.ZERO;
      for (final int part : p) {
        rank = rank.add(Z.ONE.shiftLeft(part - 1));
      }
      ranks.add(rank);
    }
    return Z.valueOf(ranks.size());
  }
}
