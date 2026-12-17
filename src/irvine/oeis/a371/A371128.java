package irvine.oeis.a371;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionDivisorCounts;

/**
 * A371128 Number of strict integer partitions of n containing all distinct divisors of all parts.
 * @author Gregory Morse
 */
public class A371128 extends LambdaSequence {

  /** Construct the sequence. */
  public A371128() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), PartitionDivisorCounts::closed));
  }
}
