package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364533 Number of strict integer partitions of n containing the sum of no pair of distinct parts. A variation of sum-free strict partitions.
 * @author Gregory Morse
 */
public class A364533 extends LambdaSequence {

  /** Construct the sequence. */
  public A364533() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      for (int i = 0; i + 1 < p.length; ++i) {
        for (int j = i + 1; j < p.length; ++j) {
          if (PartitionUtils.isPart(p, p[i] + p[j])) {
            return false;
          }
        }
      }
      return true;
    }));
  }
}
