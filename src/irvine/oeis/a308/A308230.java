package irvine.oeis.a308;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A308230 Irregular triangle: row n shows the alternating sums of partitions of n when the parts are arranged in nonincreasing order and the partitions are arranged lexicographically from [n] to [1,1,1,...,1].
 * @author Gregory Morse
 */
public class A308230 extends Sequence1 {

  private IntegerPartition mPartitions;
  private int mN = 0;

  @Override
  public Z next() {
    int[] p = mPartitions == null ? null : mPartitions.next();
    if (p == null) {
      mPartitions = new IntegerPartition(++mN);
      p = mPartitions.next();
    }
    int sum = 0;
    for (int i = 0; i < p.length; ++i) {
      sum += (i & 1) == 0 ? p[i] : -p[i];
    }
    return Z.valueOf(sum);
  }
}
