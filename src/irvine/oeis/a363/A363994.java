package irvine.oeis.a363;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A363994 a(n) is the number of partitions of n whose difference multiset has no duplicates; see Comments.
 * @author Gregory Morse
 */
public class A363994 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return IntegerPartition.count(++mN, p -> {
      final boolean[] seen = new boolean[mN + 1];
      for (int i = 0; i < p.length; ++i) {
        for (int j = 0; j < i; ++j) {
          final int d = p[j] - p[i];
          if (seen[d]) {
            return false;
          }
          seen[d] = true;
        }
      }
      return true;
    });
  }
}
