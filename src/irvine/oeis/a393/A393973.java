package irvine.oeis.a393;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A393973 Number of partitions p of n such that max(p) &lt;= 3*min(p).
 * @author Gregory Morse
 */
public class A393973 extends LambdaSequence {

  /** Construct the sequence. */
  public A393973() {
    super(1, new PartitionExtremalPartCounts(0, 0, m -> 3L * m, false)::a);
  }
}
