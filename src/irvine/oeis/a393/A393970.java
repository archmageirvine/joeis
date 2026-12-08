package irvine.oeis.a393;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A393970 Number of partitions p of n into distinct parts such that max(p) &lt; 3*min(p).
 * @author Gregory Morse
 */
public class A393970 extends LambdaSequence {

  /** Construct the sequence. */
  public A393970() {
    super(1, new PartitionExtremalPartCounts(1, 1, m -> 3L * m - 1, false)::a);
  }
}
