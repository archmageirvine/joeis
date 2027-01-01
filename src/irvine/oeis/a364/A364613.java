package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A364613 a(n) = number of partitions of n whose sum multiset is free of duplicates; see Comments.
 * @author Gregory Morse
 */
public class A364613 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // A repeated part precludes any third part because two sums would coincide.
    return DistinctPartsPartition.count(mN, p -> {
      final boolean[] seen = new boolean[mN + 1];
      for (int i = 1; i < p.length; ++i) {
        for (int j = 0; j < i; ++j) {
          final int sum = p[i] + p[j];
          if (seen[sum]) {
            return false;
          }
          seen[sum] = true;
        }
      }
      return true;
    }).add((mN & 1) == 0 ? 1 : 0);
  }
}
