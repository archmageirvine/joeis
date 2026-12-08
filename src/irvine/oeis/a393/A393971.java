package irvine.oeis.a393;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A393971 Number of partitions p of n into distinct parts such that max(p) &lt;= 3*min(p).
 * @author Gregory Morse
 */
public class A393971 extends LambdaSequence {

  /** Construct the sequence. */
  public A393971() {
    super(1, new PartitionExtremalPartCounts(1, 1, m -> 3L * m, false)::a);
  }
}
