package irvine.oeis.a403;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403213 Sum over all partitions of n of the number of distinct hook lengths in the Young diagram of the partition.
 * @author Sean A. Irvine
 */
public class A403213 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final IntegerPartition part = new IntegerPartition(++mN);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = part.next()) != null) {
      final int[] conj = IntegerPartition.dual(p);
      final Set<Integer> hooks = new HashSet<>();
      for (int i = 0; i < p.length; ++i) {
        for (int j = 0; j < p[i]; ++j) {
          hooks.add(p[i] - j + conj[j] - i - 1);
        }
      }
      sum = sum.add(hooks.size());
    }
    return sum;
  }
}
