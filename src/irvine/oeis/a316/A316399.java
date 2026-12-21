package irvine.oeis.a316;

import irvine.math.partition.DistinctPartsPartition;
import irvine.oeis.LambdaSequence;

/**
 * A316399 Number of strict integer partitions of n such that not every subset has a different average.
 * @author Gregory Morse
 */
public class A316399 extends LambdaSequence {

  /** Construct the sequence. */
  public A316399() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> !A316313.distinctAverages(p)));
  }
}
