package irvine.oeis.a371;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.EqualBlockSums;
import irvine.oeis.LambdaSequence;

/**
 * A371737 Number of quanimous strict integer partitions of n, meaning there is more than one set partition with all equal block-sums.
 * @author Gregory Morse
 */
public class A371737 extends LambdaSequence {

  /** Construct the sequence. */
  public A371737() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), p -> EqualBlockSums.maximum(p) > 1));
  }
}
