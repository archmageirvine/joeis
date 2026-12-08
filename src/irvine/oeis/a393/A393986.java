package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A393986 Number of partitions p of n into distinct parts such that max(p) &gt;= 3*min(p).
 * @author Gregory Morse
 */
public class A393986 extends LambdaSequence {

  /** Construct the sequence. */
  public A393986() {
    this(new PartitionExtremalPartCounts(1, 1, m -> 3L * m - 1, false));
  }

  private A393986(final PartitionExtremalPartCounts counts) {
    super(1, n -> Functions.DISTINCT_PARTITIONS.z(n).subtract(counts.a(n)));
  }
}
