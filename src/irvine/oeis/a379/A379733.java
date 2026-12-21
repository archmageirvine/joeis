package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.oeis.LambdaSequence;

/**
 * A379733 Number of strict integer partitions of n whose product of parts is a multiple of n.
 * @author Gregory Morse
 */
public class A379733 extends LambdaSequence {

  /** Construct the sequence. */
  public A379733() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> Functions.PRODUCT.z(p).mod(n) == 0));
  }
}
