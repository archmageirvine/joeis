package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A393985 Number of partitions p of n into distinct parts such that max(p) &gt; 3*min(p).
 * @author Gregory Morse
 */
public class A393985 extends LambdaSequence {

  /** Construct the sequence. */
  public A393985() {
    this(new PartitionExtremalPartCounts(1, 1, m -> 3L * m, false));
  }

  private A393985(final PartitionExtremalPartCounts counts) {
    super(1, n -> Functions.DISTINCT_PARTITIONS.z(n).subtract(counts.a(n)));
  }
}
