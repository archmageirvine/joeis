package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364349 Number of strict integer partitions of n containing the sum of no subset of the parts.
 * @author Gregory Morse
 */
public class A364349 extends LambdaSequence {

  /** Construct the sequence. */
  public A364349() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), p -> !A364272.containsSum(p)));
  }
}
