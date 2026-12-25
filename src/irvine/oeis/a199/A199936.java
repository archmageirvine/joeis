package irvine.oeis.a199;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A199936 Total sum of Fibonacci parts in all partitions of n.
 * @author Gregory Morse
 */
public class A199936 extends LambdaSequence {

  /** Construct the sequence. */
  public A199936() {
    super(0, n -> PartitionPartCounts.fibonacci(Math.toIntExact(n), true));
  }
}
