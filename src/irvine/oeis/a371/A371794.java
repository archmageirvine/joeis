package irvine.oeis.a371;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.EqualBlockSums;
import irvine.oeis.LambdaSequence;

/**
 * A371794 Number of non-biquanimous strict integer partitions of n.
 * @author Gregory Morse
 */
public class A371794 extends LambdaSequence {

  /** Construct the sequence. */
  public A371794() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), p -> !EqualBlockSums.split(p, 2)));
  }
}
