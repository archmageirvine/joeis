package irvine.oeis.a316;

import irvine.math.partition.DistinctPartsPartition;
import irvine.oeis.LambdaSequence;

/**
 * A316400 Number of strict integer partitions of n that are knapsack (every subset has a different sum) but not every subset has a different average.
 * @author Gregory Morse
 */
public class A316400 extends LambdaSequence {

  /** Construct the sequence. */
  public A316400() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> A316402.knapsack(p) && !A316313.distinctAverages(p)));
  }
}
