package irvine.oeis.a325;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.PartitionFrequencies;
import irvine.oeis.Sequence0;

/**
 * A325415 Number of distinct sums of omega-sequences of integer partitions of n.
 * @author Gregory Morse
 */
public class A325415 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Set<Long> seen = new HashSet<>();
    final IntegerPartition partitions = new IntegerPartition(mN);
    int[] p;
    while ((p = partitions.next()) != null) {
      seen.add(Arrays.stream(PartitionFrequencies.omega(p)).asLongStream().sum());
    }
    return Z.valueOf(seen.size());
  }
}
