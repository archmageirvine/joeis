package irvine.oeis.a393;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A393972 Number of partitions p of n such that max(p) &lt; 3*min(p).
 * @author Gregory Morse
 */
public class A393972 extends LambdaSequence {

  /** Construct the sequence. */
  public A393972() {
    super(1, new PartitionExtremalPartCounts(0, 0, m -> 3L * m - 1, false)::a);
  }
}
