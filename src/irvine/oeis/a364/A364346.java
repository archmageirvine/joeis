package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364346 Number of strict integer partitions of n such that there is no ordered triple of parts (a,b,c) (repeats allowed) satisfying a + b = c. A variation of sum-free strict partitions.
 * @author Gregory Morse
 */
public class A364346 extends LambdaSequence {

  /** Construct the sequence. */
  public A364346() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      for (int j = 0; j < p.length; ++j) {
        for (int k = j; k < p.length; ++k) {
          if (PartitionUtils.isPart(p, p[j] + p[k])) {
            return false;
          }
        }
      }
      return true;
    }));
  }
}
