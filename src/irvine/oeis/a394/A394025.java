package irvine.oeis.a394;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A394025 Number of partitions p of n into distinct parts such that max(p) = 1 + 3*min(p).
 * @author Gregory Morse
 */
public class A394025 extends LambdaSequence {

  /** Construct the sequence. */
  public A394025() {
    super(1, new PartitionExtremalPartCounts(1, 1, m -> 3L * m + 1, true)::a);
  }
}
