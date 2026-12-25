package irvine.oeis.a144;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A144115 Total number of Fibonacci parts in all partitions of n.
 * @author Gregory Morse
 */
public class A144115 extends LambdaSequence {

  /** Construct the sequence. */
  public A144115() {
    super(1, n -> PartitionPartCounts.fibonacci(Math.toIntExact(n), false));
  }
}
