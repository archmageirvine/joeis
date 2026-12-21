package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364670 Number of strict integer partitions of n with a part equal to the sum of two distinct others. A variation of sum-full strict partitions.
 * @author Gregory Morse
 */
public class A364670 extends LambdaSequence {

  /** Construct the sequence. */
  public A364670() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      for (int j = 0; j < p.length; ++j) {
        for (int k = j + 1; k < p.length; ++k) {
          if (PartitionUtils.isPart(p, p[j] + p[k])) {
            return true;
          }
        }
      }
      return false;
    }));
  }
}
