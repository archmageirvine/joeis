package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364464 Number of strict integer partitions of n where no part is the difference of two consecutive parts.
 * @author Gregory Morse
 */
public class A364464 extends LambdaSequence {

  /** Construct the sequence. */
  public A364464() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      for (int j = 1; j < p.length; ++j) {
        if (PartitionUtils.isPart(p, p[j - 1] - p[j])) {
          return false;
        }
      }
      return true;
    }));
  }
}
