package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364536 Number of strict integer partitions of n where some part is a difference of two consecutive parts.
 * @author Gregory Morse
 */
public class A364536 extends LambdaSequence {

  /** Construct the sequence. */
  public A364536() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      for (int i = 0; i + 1 < p.length; ++i) {
        if (PartitionUtils.isPart(p, p[i] - p[i + 1])) {
          return true;
        }
      }
      return false;
    }));
  }
}
