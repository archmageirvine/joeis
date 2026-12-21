package irvine.oeis.a316;

import irvine.math.partition.DistinctPartsPartition;
import irvine.oeis.LambdaSequence;

/**
 * A316401 Number of strict integer partitions of n that are not knapsack (not every subset has a different sum) but every subset has a different average.
 * @author Gregory Morse
 */
public class A316401 extends LambdaSequence {

  /** Construct the sequence. */
  public A316401() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> !A316402.knapsack(p) && A316313.distinctAverages(p)));
  }
}
