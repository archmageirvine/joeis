package irvine.oeis.a371;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.EqualBlockSums;
import irvine.oeis.LambdaSequence;

/**
 * A371736 Number of non-quanimous strict integer partitions of n, meaning no set partition with more than one block has all equal block-sums.
 * @author Gregory Morse
 */
public class A371736 extends LambdaSequence {

  /** Construct the sequence. */
  public A371736() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), p -> EqualBlockSums.maximum(p) <= 1));
  }
}
